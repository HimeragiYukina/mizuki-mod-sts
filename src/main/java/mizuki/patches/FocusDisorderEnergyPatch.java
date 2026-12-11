package mizuki.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpireInstrumentPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardQueueItem;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import javassist.CannotCompileException;
import javassist.expr.ExprEditor;
import javassist.expr.FieldAccess;
import mizuki.actions.FocusDisorderPlayAction;

@SpirePatch(clz = AbstractCard.class, method = "hasEnoughEnergy")
public class FocusDisorderEnergyPatch {
    public static int availableEnergy(AbstractCard card, int actual) {
        if (AbstractDungeon.actionManager != null && !AbstractDungeon.actionManager.cardQueue.isEmpty()) {
            CardQueueItem item = AbstractDungeon.actionManager.cardQueue.get(0);
            if (item instanceof FocusDisorderPlayAction.PaidQueueItem && item.card == card)
                return Integer.MAX_VALUE;
        }
        return actual;
    }

    @SpireInstrumentPatch
    public static ExprEditor instrument() {
        return new ExprEditor() {
            @Override
            public void edit(FieldAccess field) throws CannotCompileException {
                if (field.isReader() && field.getClassName().equals("com.megacrit.cardcrawl.ui.panels.EnergyPanel")
                        && field.getFieldName().equals("totalCount")) {
                    // Preserve every other legality check and ordinary energy deduction.
                    field.replace("{ $_ = mizuki.patches.FocusDisorderEnergyPatch.availableEnergy(this, $proceed($$)); }");
                }
            }
        };
    }
}
