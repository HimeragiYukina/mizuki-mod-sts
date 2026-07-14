package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.InflictNervousImpairmentPower;
import mizuki.util.CardStats;

public class Ascension extends BaseCard {

    public static final String ID = makeID(Ascension.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            AbstractCard.CardType.POWER,
            AbstractCard.CardRarity.RARE,
            AbstractCard.CardTarget.SELF,
            1
    );

    private static final int MAGIC = 3;
    private static final int UPG_MAGIC = 1;

    public Ascension() {
        super(ID, info);
        setSelfRetain(false, true);
        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ApplyPowerAction(p, p, new InflictNervousImpairmentPower(p, magicNumber), magicNumber));
    }
}
