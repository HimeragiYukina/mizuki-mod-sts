package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainGoldAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class Heritage extends BaseCard {

    public static final String ID = makeID(Heritage.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );

    public Heritage() {
        super(ID, info);
        setCostUpgrade(0);
        setMagic(5);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster abstractMonster) {
        addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, magicNumber), magicNumber));
        addToBot(new GainGoldAction(this.magicNumber));
    }
}
