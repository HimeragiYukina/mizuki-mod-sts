package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.InflictNervousImpairmentPower;
import mizuki.util.CardStats;

public class TraumaticHysteria extends BaseCard {
    public static final String ID = makeID(TraumaticHysteria.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.BASIC,
            CardTarget.SELF,
            1
    );

    public TraumaticHysteria() {
        super(ID, info);
        setMagic(1);
        setCostUpgrade(0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new InflictNervousImpairmentPower(p, magicNumber), magicNumber));
    }
}
