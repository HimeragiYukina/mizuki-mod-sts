package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.screens.CardRewardScreen;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDrawPileEffect;
import mizuki.cards.BaseCard;
import mizuki.cards.Hesitation;
import mizuki.cards.OriginiumsI;

import java.util.ArrayList;

public class EvolutionAction extends AbstractGameAction {
    private boolean retrieveCard = false;

    private boolean upgraded = false;

    public EvolutionAction(boolean upgraded) {
        this.actionType = AbstractGameAction.ActionType.CARD_MANIPULATION;
        this.duration = Settings.ACTION_DUR_FAST;
        this.upgraded = upgraded;
    }

    public void update() {
        if (this.duration == Settings.ACTION_DUR_FAST) {
            AbstractDungeon.cardRewardScreen.customCombatOpen(generateCardChoices(), CardRewardScreen.TEXT[1], false);
            tickDuration();
            return;
        }
        if (!this.retrieveCard) {
            if (AbstractDungeon.cardRewardScreen.discoveryCard != null) {
                AbstractCard disCard = AbstractDungeon.cardRewardScreen.discoveryCard.makeStatEquivalentCopy();
                disCard.current_x = -1000.0F * Settings.xScale;
                AbstractDungeon.effectList.add(new ShowCardAndAddToDrawPileEffect(disCard,
                        Settings.WIDTH / 2.0F - AbstractCard.IMG_WIDTH / 2.0F - 10.0F * Settings.xScale,
                        Settings.HEIGHT / 2.0F, true, false));
                AbstractDungeon.cardRewardScreen.discoveryCard = null;
            }
            this.retrieveCard = true;
        }
        tickDuration();
    }

    private ArrayList<AbstractCard> generateCardChoices() {
        ArrayList<AbstractCard> cards = new ArrayList<>();
        if (this.upgraded) {
            {
                BaseCard card0 = new OriginiumsI();
                card0.upgrade();
                cards.add(card0);
            }
            {
                BaseCard card1 = new Hesitation();
                card1.upgrade();
                cards.add(card1);
            }
        } else {
            cards.add(new OriginiumsI());
            cards.add(new Hesitation());
        }
        return cards;
    }
}
