package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.UmbrellaTipAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class UmbrellaTip extends BaseCard {
    public static final String ID = makeID(UmbrellaTip.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 6;
    private static final int UPG_DAMAGE = 3;
    private static final int ADDITIONAL_DMG = 6;
    private static final int UPG_ADDITIONAL_DMG = 3;
    private static final int HOPE_DOWN = 1;

    public UmbrellaTip() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(ADDITIONAL_DMG, UPG_ADDITIONAL_DMG);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new UmbrellaTipAction(m, p, HOPE_DOWN, this.damage, this.magicNumber));
    }
}
