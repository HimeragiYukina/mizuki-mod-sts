package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.GainEnergyPower;
import mizuki.util.CardStats;

public class PulseOfTheOcean extends BaseCard {
    public static final String ID = makeID(PulseOfTheOcean.class.getSimpleName());
    public static final int NERVOUS_DMG = 4;
    public static final int UPG_NERVOUS_DMG = -1;
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public PulseOfTheOcean() {
        super(ID, info);
        setCostUpgrade(0);
        setMagic(NERVOUS_DMG, UPG_NERVOUS_DMG);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster abstractMonster) {
        addToBot(new ApplyNervousAction(p, p, magicNumber));
        addToBot(new ApplyPowerAction(p, p, new GainEnergyPower(p, p, 1), 1));
    }
}
