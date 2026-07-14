package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.DoubleHopeAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class BuyNowPrintNow extends BaseCard {

    public static final String ID = makeID(BuyNowPrintNow.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public BuyNowPrintNow() {
        super(ID, info);
        setCostUpgrade(0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster abstractMonster) {
        addToBot(new DoubleHopeAction(p, p));
    }
}
