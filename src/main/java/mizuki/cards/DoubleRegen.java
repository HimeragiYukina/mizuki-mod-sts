package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.DoubleRegenAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class DoubleRegen extends BaseCard {

    public static final String ID = makeID(DoubleRegen.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public DoubleRegen() {
        super(ID, info);
        setMagic(2);
        setCostUpgrade(0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new DoubleRegenAction(p, p, this.magicNumber));
    }

}
