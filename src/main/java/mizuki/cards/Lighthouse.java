package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.LighthousePower;
import mizuki.util.CardStats;

import static mizuki.util.MizukiConstants.LIGHT_HOUSE_NERVOUS_LOSS;

public class Lighthouse extends BaseCard {
    public static final String ID = makeID(Lighthouse.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2
    );

    public Lighthouse() {
        super(ID, info);
        setMagic(LIGHT_HOUSE_NERVOUS_LOSS);
        setEthereal(true, false);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ApplyPowerAction(p, p, new LighthousePower(p, magicNumber)));
    }
}
