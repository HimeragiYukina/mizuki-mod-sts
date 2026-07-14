package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import mizuki.powers.HopePower;

public class DoubleHopeAction extends AbstractGameAction {

    public DoubleHopeAction(AbstractCreature target, AbstractCreature source) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.POWER;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    public void update() {
        AbstractCreature p = this.target;
        HopePower hopePower = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hopePower != null) {
            int hopeAmount = hopePower.amount;
            addToTop(new ApplyPowerAction(p, p, new HopePower(p, p, hopeAmount), hopeAmount));
        }
        isDone = true;
    }
}
