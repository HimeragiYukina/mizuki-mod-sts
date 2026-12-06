package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.util.CardTargeting;

public class ReplayCardAction extends AbstractGameAction {
    private final AbstractCard copy;
    private final AbstractMonster preferred;
    public ReplayCardAction(AbstractCard copy, AbstractMonster preferred) {
        this.copy = copy; this.preferred = preferred;
    }
    @Override public void update() {
        isDone = true;
        AbstractDungeon.actionManager.addCardQueueItem(new CardTargeting.TargetedQueueItem(copy, preferred, true), true);
    }
}
