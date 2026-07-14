package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.NervousImpairmentPower;
import mizuki.util.CardStats;

public class OnFire extends BaseCard {

    public static final String ID = makeID(OnFire.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            0
    );

    public OnFire() {
        super(ID, info);
        setMagic(3, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ReducePowerAction(p, p, NervousImpairmentPower.POWER_ID, this.magicNumber));
    }

}
