package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ResistanceAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Resistance extends BaseCard {
    public static final String ID = makeID(Resistance.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            2
    );

    private static final int DAMAGE = 5;
    private static final int UPG_DAMAGE = 5;
    private static final int HOPE_DAMAGE = 10;
    private static final int UPG_HOPE_DAMAGE = 5;

    public Resistance() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(HOPE_DAMAGE, UPG_HOPE_DAMAGE);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ResistanceAction(m, p, damage, magicNumber));
    }
}
