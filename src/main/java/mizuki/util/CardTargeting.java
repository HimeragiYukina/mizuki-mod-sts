package mizuki.util;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardQueueItem;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/** Actual-play targets and execution-time target selection for the two automatic effects. */
public final class CardTargeting {
    private static final Map<AbstractCard, WeakReference<AbstractMonster>> targets = new WeakHashMap<>();
    private CardTargeting() {}

    public static void record(AbstractCard card, AbstractMonster target) {
        targets.put(card, new WeakReference<>(target));
    }
    public static AbstractMonster lastTarget(AbstractCard card) {
        WeakReference<AbstractMonster> ref = targets.get(card);
        return ref == null ? null : ref.get();
    }
    public static boolean requiresEnemy(AbstractCard card) {
        return card.target == AbstractCard.CardTarget.ENEMY || card.target == AbstractCard.CardTarget.SELF_AND_ENEMY;
    }
    public static boolean isLegal(AbstractCard card, AbstractMonster target) {
        if (target == null || AbstractDungeon.currMapNode == null || AbstractDungeon.getCurrRoom() == null || AbstractDungeon.getCurrRoom().monsters == null)
            return false;
        if (!AbstractDungeon.getCurrRoom().monsters.monsters.contains(target)
                || target.isDeadOrEscaped() || target.isDying || target.isEscaping || target.currentHealth <= 0)
            return false;
        // Eligibility only: the real queue item still determines whether energy is paid.
        boolean previous = card.isInAutoplay;
        try {
            card.isInAutoplay = true;
            return card.canUse(AbstractDungeon.player, target);
        } finally {
            card.isInAutoplay = previous;
        }
    }
    public static AbstractMonster resolve(AbstractCard card, AbstractMonster preferred, AbstractMonster fallback) {
        if (!requiresEnemy(card)) return null;
        if (isLegal(card, preferred)) return preferred;
        if (isLegal(card, fallback)) return fallback;
        ArrayList<AbstractMonster> legal = new ArrayList<>();
        if (AbstractDungeon.currMapNode != null && AbstractDungeon.getCurrRoom() != null && AbstractDungeon.getCurrRoom().monsters != null) {
            for (AbstractMonster monster : AbstractDungeon.getCurrRoom().monsters.monsters)
                if (isLegal(card, monster)) legal.add(monster);
        }
        if (legal.isEmpty()) return null;
        return legal.size() == 1 ? legal.get(0) : legal.get(AbstractDungeon.cardRandomRng.random(legal.size() - 1));
    }
    public static class TargetedQueueItem extends CardQueueItem {
        public final AbstractMonster preferred;
        public TargetedQueueItem(AbstractCard card, AbstractMonster preferred, boolean free) {
            super(card, preferred, EnergyPanel.getCurrentEnergy(), false, free);
            this.preferred = preferred;
        }
    }
}
