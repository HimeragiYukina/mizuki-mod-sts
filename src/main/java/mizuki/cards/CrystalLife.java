package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.RegenPower;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class CrystalLife extends BaseCard {
    public static final String ID = makeID(CrystalLife.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;
    private static final int NERVOUS_DAMAGE = 5;
    private static final int UPG_NERVOUS_DAMAGE = 1;

    public CrystalLife() {
        super(ID, info);

        setDamage(DAMAGE, UPG_DAMAGE);

        setMagic(NERVOUS_DAMAGE, UPG_NERVOUS_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        if (p.hasPower(RegenPower.POWER_ID)) {
            addToBot(new ApplyNervousAction(m, p, magicNumber));
        }
    }
}
