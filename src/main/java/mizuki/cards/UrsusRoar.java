package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.UrsusRoarPower;
import mizuki.util.CardStats;

public class UrsusRoar extends BaseCard {

    public static final String ID = makeID(UrsusRoar.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    private static final int VALUE = 3;

    public UrsusRoar() {
        super(ID, info);
        setMagic(VALUE);
        setExhaust(true);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new UrsusRoarPower(p, this.magicNumber, this.magicNumber)));
    }
}
