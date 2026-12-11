package mizuki.patches;

import com.evacipated.cardcrawl.modthespire.lib.*;
import com.megacrit.cardcrawl.actions.GameActionManager;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardQueueItem;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.util.CardTargeting;

public class CardTargetingPatch {
    @SpirePatch(clz = AbstractPlayer.class, method = "useCard")
    public static class RecordActualTarget {
        @SpirePrefixPatch
        public static void before(AbstractPlayer __instance, AbstractCard c, AbstractMonster monster, int energyOnUse) {
            CardTargeting.record(c, monster);
        }
    }
    @SpirePatch(clz = GameActionManager.class, method = "getNextAction")
    public static class ResolveWhenDequeued {
        @SpirePrefixPatch
        public static void before(GameActionManager __instance) {
            // Match native queue priority: finish queued actions before choosing a target.
            if (!__instance.actions.isEmpty() || !__instance.preTurnActions.isEmpty()) return;
            while (!__instance.cardQueue.isEmpty()) {
                CardQueueItem first = __instance.cardQueue.get(0);
                if (!(first instanceof CardTargeting.TargetedQueueItem)) return;
                CardTargeting.TargetedQueueItem item = (CardTargeting.TargetedQueueItem) first;
                if (!CardTargeting.requiresEnemy(item.card)) return;
                item.monster = CardTargeting.resolve(item.card, item.preferred, item.monster);
                if (item.monster != null) return;
                __instance.cardQueue.remove(0);
            }
        }
    }
}
