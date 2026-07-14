package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.powers.DeterminationPower;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Determination extends BaseCard {
    public static final String ID = makeID(Determination.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            1
    );

    private static final int REGENS = 3;

    public Determination() {
        super(ID, info);
        setCostUpgrade(0);
        setMagic(REGENS);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ApplyPowerAction(p, p, new DeterminationPower(p)));
    }
}
