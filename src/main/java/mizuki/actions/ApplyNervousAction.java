package mizuki.actions;

import com.evacipated.cardcrawl.mod.stslib.powers.StunMonsterPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mizuki.powers.NervousImpairmentPower;

import static mizuki.util.MizukiConstants.*;

public class ApplyNervousAction extends AbstractGameAction {

    public ApplyNervousAction(AbstractCreature target, AbstractCreature source, int amount) {
        this.target = target;
        this.source = source;
        this.amount = amount;
        this.actionType = ActionType.DEBUFF;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    public void update() {
        if (target.getPower(StunMonsterPower.POWER_ID) != null) {
            isDone = true;
            return;
        }
        NervousImpairmentPower newPower = new NervousImpairmentPower(target, source, amount);
        AbstractPower abstractPower = target.getPower(NervousImpairmentPower.POWER_ID);
        if (abstractPower == null && newPower.amount >= NERVOUS_IMPAIRMENT_THRESHOLD) {
            // A single application that reaches the threshold: detonate at once.
            // Apply then remove so on-gain triggers (Intoxication, Mega Evolution) still fire,
            // then resolve the detonation into a stack of Frenzy.
            AbstractDungeon.actionManager.addToTop(new ApplyFrenzyAction(newPower.owner));
            AbstractDungeon.actionManager.addToTop(
                    new RemoveSpecificPowerAction(newPower.owner, newPower.owner, NervousImpairmentPower.POWER_ID));
        }
        AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(target, source, newPower, amount));
        isDone = true;
    }
}
