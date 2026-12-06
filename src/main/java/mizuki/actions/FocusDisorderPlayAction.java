package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardQueueItem;
import mizuki.util.CardTargeting;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

/** Ordinary paid queue entry, marked only to bypass the energy eligibility comparison. */
public class FocusDisorderPlayAction extends AbstractGameAction {
    private final AbstractCard card;

    public FocusDisorderPlayAction(AbstractCard card) { this.card = card; }

    public static class PaidQueueItem extends CardTargeting.TargetedQueueItem {
        public PaidQueueItem(AbstractCard card) { super(card, null, false); }
    }

    @Override
    public void update() {
        isDone = true;
        if (!AbstractDungeon.player.hand.contains(card)) return;
        for (CardQueueItem item : AbstractDungeon.actionManager.cardQueue) {
            if (item.card == card) return;
        }
        AbstractDungeon.actionManager.cardQueue.add(new PaidQueueItem(card));
    }
}
