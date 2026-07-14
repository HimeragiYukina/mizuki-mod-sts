package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.IntoxicationPower;
import mizuki.util.CardStats;

public class Intoxication extends BaseCard {
    public static final String ID = makeID(Intoxication.class.getSimpleName());
    public static final int CARD_DRAW = 1;
    public static final int UPG_CARD_DRAW = 1;
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2
    );

    public Intoxication() {
        super(ID, info);
        setMagic(CARD_DRAW, UPG_CARD_DRAW);
        setEthereal(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ApplyPowerAction(p, p, new IntoxicationPower(p, magicNumber), magicNumber));
    }
}
