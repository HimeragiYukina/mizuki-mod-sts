package mizuki.powers;

import com.evacipated.cardcrawl.mod.stslib.actions.common.AutoplayCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static mizuki.MizukiMod.makeID;

public class FocusDisorderPower extends BasePower {
    public static final String POWER_ID = makeID(FocusDisorderPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    private boolean autoPlayedThisTurn = false;

    public FocusDisorderPower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    @Override
    public void atStartOfTurn() {
        autoPlayedThisTurn = false;
    }

    @Override
    public void onCardDraw(AbstractCard card) {
        if (autoPlayedThisTurn) return;
        if (card.type != AbstractCard.CardType.SKILL) return;
        autoPlayedThisTurn = true;
        addToBot(new AutoplayCardAction(card, AbstractDungeon.player.hand));
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
