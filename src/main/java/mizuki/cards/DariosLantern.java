package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.DariosLanternAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.NervousImpairmentPower;
import mizuki.util.CardStats;

public class DariosLantern extends BaseCard {
    public static final String ID = makeID(DariosLantern.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;
    private static final int NERVOUS_DOWN = 4;
    private static final int UPG_NERVOUS_DOWN = 2;

    private static final int HOPE_DOWN = 1;

    public DariosLantern() {
        super(ID, info);
        setCostUpgrade(0);
        setDamage(DAMAGE, UPG_DAMAGE); //Sets the card's damage and how much it changes when upgraded.
        setMagic(NERVOUS_DOWN, UPG_NERVOUS_DOWN);
        this.cardsToPreview = new LingeringGlimmer();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        addToBot(new ReducePowerAction(p, p, NervousImpairmentPower.POWER_ID, this.magicNumber));
        addToBot(new DariosLanternAction(p, p, HOPE_DOWN));
    }
}
