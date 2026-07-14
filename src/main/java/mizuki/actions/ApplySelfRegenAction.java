package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.powers.RegenPower;
import mizuki.powers.HopePower;

public class ApplySelfRegenAction extends AbstractGameAction {

    public ApplySelfRegenAction(AbstractCreature target, AbstractCreature source, int amount) {
        this.target = target;
        this.source = source;
        this.amount = amount;
        this.actionType = ActionType.HEAL;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    public void update() {
        // amount is the conversion cap: turn up to that much Hope into the same amount of Regen.
        AbstractCreature p = this.target;
        HopePower hopePower = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hopePower != null && hopePower.amount > 0) {
            int converted = Math.min(this.amount, hopePower.amount);
            addToTop(new ApplyPowerAction(p, p, new RegenPower(p, converted)));
            addToTop(new ReducePowerAction(p, p, HopePower.POWER_ID, converted));
        }
        isDone = true;
    }
}
