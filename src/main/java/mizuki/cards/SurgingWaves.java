package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.SurgingWavesAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class SurgingWaves extends BaseCard {
    public static final String ID = makeID(SurgingWaves.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ALL_ENEMY,
            1
    );

    private static final int DAMAGE = 2;
    private static final int HITS = 3;
    private static final int UPG_HITS = 1;
    private static final int NERVOUS_DAMAGE = 1;

    public SurgingWaves() {
        super(ID, info);

        setDamage(DAMAGE);

        setMagic(HITS, UPG_HITS);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        for (int i = 0; i < this.magicNumber; i++) {
            addToBot(new SurgingWavesAction(this, NERVOUS_DAMAGE));
        }
    }
}
