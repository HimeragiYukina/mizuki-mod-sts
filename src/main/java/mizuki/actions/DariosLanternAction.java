package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import mizuki.cards.LingeringGlimmer;
import mizuki.powers.HopePower;

public class DariosLanternAction extends AbstractGameAction {

    private int hopeDown = 1;

    public DariosLanternAction(AbstractCreature target, AbstractCreature source, int hopeDown) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.CARD_MANIPULATION;
        this.duration = Settings.ACTION_DUR_FAST;
        this.hopeDown = hopeDown;
    }

    public void update() {
        AbstractCreature p = this.target;
        HopePower hopePower = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hopePower != null) {
            int hopeAmount = hopePower.amount;
            if (hopeAmount >= hopeDown) {
                addToTop(new MakeTempCardInDrawPileAction(new LingeringGlimmer(), 1, true, true));
                addToTop(new ReducePowerAction(p, p, HopePower.POWER_ID, hopeDown));
            }
        }
        isDone = true;
    }
}
