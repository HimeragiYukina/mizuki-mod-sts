package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class DimmedLighthouse extends BaseCard {

    public static final String ID = makeID(DimmedLighthouse.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            0
    );

    public DimmedLighthouse() {
        super(ID, info);
        setMagic(2, 1);
        setCustomVar("selfni", 2, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster abstractMonster) {
        addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, magicNumber), magicNumber));
        addToBot(new ApplyNervousAction(p, p, customVar("selfni")));
    }
}
