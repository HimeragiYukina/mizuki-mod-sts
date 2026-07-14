package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.TranquilEraPower;
import mizuki.util.CardStats;

public class TranquilEra extends BaseCard {
    public static final String ID = makeID(TranquilEra.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    private static final int HOPE_PER_TURN = 1;
    private static final int UPG_HOPE_PER_TURN = 1;

    public TranquilEra() {
        super(ID, info);

        setMagic(HOPE_PER_TURN, UPG_HOPE_PER_TURN);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new TranquilEraPower(p, magicNumber), magicNumber));
    }
}
