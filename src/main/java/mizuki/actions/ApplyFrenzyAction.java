package mizuki.actions;

import com.evacipated.cardcrawl.mod.stslib.actions.common.StunMonsterAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mizuki.powers.FrenzyPower;
import mizuki.relics.Marionette;

import static mizuki.util.MizukiConstants.FRENZY_DAMAGE_PER_STACK;
import static mizuki.util.MizukiConstants.NERVOUS_IMPAIRMENT_STUN_TURN;

/**
 * The detonation effect of Nervous Impairment: apply 1 Frenzy to the bearer,
 * who then loses HP equal to FRENZY_DAMAGE_PER_STACK x its (new) Frenzy stacks.
 * A monster is additionally stunned the first time it gains Frenzy.
 */
public class ApplyFrenzyAction extends AbstractGameAction {
    private final AbstractCreature owner;

    public ApplyFrenzyAction(AbstractCreature owner) {
        this.owner = owner;
        this.actionType = ActionType.DEBUFF;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    @Override
    public void update() {
        AbstractPower existing = owner.getPower(FrenzyPower.POWER_ID);
        int newStacks = (existing == null ? 0 : existing.amount) + 1;
        boolean firstTime = existing == null;

        // addToTop in reverse order so these resolve before any ApplyNervousActions
        // already in the queue (e.g. remaining hits of a multi-hit attack or on-attack
        // triggers) -- stunned targets must not keep accumulating Nervous Impairment.
        addToTop(new DamageAction(owner,
                new DamageInfo(owner, FRENZY_DAMAGE_PER_STACK * newStacks, DamageInfo.DamageType.HP_LOSS),
                AbstractGameAction.AttackEffect.POISON));

        if (firstTime && owner instanceof AbstractMonster && !owner.isDeadOrEscaped()) {
            addToTop(new StunMonsterAction((AbstractMonster) owner, owner, NERVOUS_IMPAIRMENT_STUN_TURN));
        }

        addToTop(new ApplyPowerAction(owner, owner, new FrenzyPower(owner, 1), 1));

        // Marionette adds bonus HP loss on enemy detonations.
        Marionette.onDetonation(owner);

        isDone = true;
    }
}
