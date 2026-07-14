package mizuki.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpireInstrumentPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import javassist.CannotCompileException;
import javassist.expr.ExprEditor;
import javassist.expr.MethodCall;
import mizuki.character.MizukiCharacter;
import mizuki.util.ModConfig;

/**
 * When the "lock content to Mizuki" setting is enabled, keeps Mizuki cards out
 * of the any-color card sources other characters can reach. Both
 * CardLibrary.getAnyColorCard overloads build their candidate CardGroup with
 * addToBottom calls, so a single filter wrapped around those calls covers
 * every caller: Prismatic Shard rewards (AbstractDungeon, CardRewardScreen)
 * and the Watcher's Foreign Influence. The Diverse modifier goes through
 * AbstractPlayer.getCardPool instead and is handled in MizukiCharacter.
 */
public class CardPoolPatch {
    public static boolean shouldExcludeCard(AbstractCard card) {
        return card != null
                && card.color == MizukiCharacter.Meta.CARD_COLOR
                && ModConfig.isContentLockedToMizuki()
                && AbstractDungeon.player != null
                && AbstractDungeon.player.chosenClass != MizukiCharacter.Meta.MIZUKI_CHARACTER;
    }

    private static ExprEditor skipExcludedCards() {
        return new ExprEditor() {
            @Override
            public void edit(MethodCall m) throws CannotCompileException {
                if (m.getMethodName().equals("addToBottom")
                        && m.getClassName().equals("com.megacrit.cardcrawl.cards.CardGroup")) {
                    m.replace("if (!mizuki.patches.CardPoolPatch.shouldExcludeCard($1)) { $proceed($$); }");
                }
            }
        };
    }

    @SpirePatch(clz = CardLibrary.class, method = "getAnyColorCard",
            paramtypez = {AbstractCard.CardRarity.class})
    public static class AnyColorByRarity {
        @SpireInstrumentPatch
        public static ExprEditor patch() {
            return skipExcludedCards();
        }
    }

    @SpirePatch(clz = CardLibrary.class, method = "getAnyColorCard",
            paramtypez = {AbstractCard.CardType.class, AbstractCard.CardRarity.class})
    public static class AnyColorByTypeAndRarity {
        @SpireInstrumentPatch
        public static ExprEditor patch() {
            return skipExcludedCards();
        }
    }
}
