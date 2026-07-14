package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.PriceOfPeacePower;
import mizuki.util.CardStats;

public class PriceOfPeace extends BaseCard {

    public static final String ID = makeID(PriceOfPeace.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );

    public PriceOfPeace() {
        super(ID, info);
        setMagic(1);
        setCostUpgrade(0);
        setEthereal(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new PriceOfPeacePower(p, magicNumber), magicNumber));
    }
}
