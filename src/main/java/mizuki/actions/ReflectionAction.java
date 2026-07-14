package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.RegenPower;
import mizuki.powers.NervousImpairmentPower;

public class ReflectionAction extends AbstractGameAction {

    public ReflectionAction(AbstractCreature target, AbstractCreature source) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.POWER;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    public void update() {
        AbstractCreature p = this.target;
        AbstractPower abstractPower = p.getPower(NervousImpairmentPower.POWER_ID);
        if (abstractPower != null) {
            int nervousAmount = abstractPower.amount;
            addToTop(new ApplyPowerAction(p, p, new RegenPower(p, nervousAmount)));
            addToTop(new RemoveSpecificPowerAction(p, p, NervousImpairmentPower.POWER_ID));
        }
        isDone = true;
    }
}
