package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ReflectionAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Reflection extends BaseCard {

    public static final String ID = makeID(Reflection.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            0
    );

    public Reflection() {
        super(ID, info);
        setSelfRetain(false, true);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new ReflectionAction(p, p));
    }
}
