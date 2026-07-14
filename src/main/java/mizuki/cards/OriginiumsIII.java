package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.OriginiumsPower;
import mizuki.util.CardStats;

public class OriginiumsIII extends BaseCard {
    public static final String ID = makeID(OriginiumsIII.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            1
    );

    private static final int DAMAGE_PER_TURN = 3;

    public OriginiumsIII() {
        super(ID, info);
        setCostUpgrade(0);
        setDamage(0);
        setMagic(DAMAGE_PER_TURN);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ApplyPowerAction(p, p, new OriginiumsPower(p)));
    }
}
