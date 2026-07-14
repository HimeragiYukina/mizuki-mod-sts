package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.ReturnToNestPower;
import mizuki.util.CardStats;

public class ReturnToNest extends BaseCard {
    public static final String ID = makeID(ReturnToNest.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    private static final int NERVOUS_DAMAGE = 1;
    private static final int UPG_NERVOUS_DAMAGE = 1;

    public ReturnToNest() {
        super(ID, info);

        setMagic(NERVOUS_DAMAGE, UPG_NERVOUS_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new ReturnToNestPower(p, magicNumber), magicNumber));
    }
}
