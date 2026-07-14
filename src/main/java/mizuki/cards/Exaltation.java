package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.ExaltationPower;
import mizuki.util.CardStats;

public class Exaltation extends BaseCard {
    public static final String ID = makeID(Exaltation.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    private static final int STRENGTH_PER_TURN = 2;
    private static final int UPG_STRENGTH_PER_TURN = 1;

    public Exaltation() {
        super(ID, info);

        setMagic(STRENGTH_PER_TURN, UPG_STRENGTH_PER_TURN);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new ExaltationPower(p, magicNumber), magicNumber));
    }
}
