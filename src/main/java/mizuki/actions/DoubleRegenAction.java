package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.powers.RegenPower;

public class DoubleRegenAction extends AbstractGameAction {

    private int regenAmountIfNone = 0;

    public DoubleRegenAction(AbstractCreature target, AbstractCreature source, int regenAmountIfNone) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.POWER;
        this.duration = Settings.ACTION_DUR_FAST;
        this.regenAmountIfNone = regenAmountIfNone;
    }

    public void update() {
        AbstractCreature p = this.target;
        RegenPower regenPower = (RegenPower) p.getPower(RegenPower.POWER_ID);
        if (regenPower != null) {
            addToTop(new ApplyPowerAction(p, p, new RegenPower(p, regenPower.amount)));
        } else {
            addToTop(new ApplyPowerAction(p, p, new RegenPower(p, regenAmountIfNone)));
        }
        isDone = true;
    }
}
