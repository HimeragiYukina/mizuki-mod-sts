package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class SurgingWavesAction extends AbstractGameAction {
    private final AbstractCard card;
    private final int nervousAmount;

    public SurgingWavesAction(AbstractCard card, int nervousAmount) {
        this.card = card;
        this.nervousAmount = nervousAmount;
        this.actionType = ActionType.DAMAGE;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    @Override
    public void update() {
        // Target is chosen at execution time, like AttackDamageRandomEnemyAction,
        // so each wave can hit whoever is still alive.
        AbstractMonster target = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (target != null) {
            card.calculateCardDamage(target);
            addToTop(new ApplyNervousAction(target, AbstractDungeon.player, nervousAmount));
            addToTop(new DamageAction(target,
                    new DamageInfo(AbstractDungeon.player, card.damage, card.damageTypeForTurn),
                    AttackEffect.SLASH_HORIZONTAL));
        }
        isDone = true;
    }
}
