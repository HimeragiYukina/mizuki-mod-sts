package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class Call extends BaseCard {
    public static final String ID = makeID(Call.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 7;
    private static final int UPG_DAMAGE = 2;
    private static final int NERVOUS_DAMAGE = 2;
    private static final int UPG_NERVOUS_DAMAGE = 1;

    public Call() {
        super(ID, info);

        setDamage(DAMAGE, UPG_DAMAGE);

        setMagic(NERVOUS_DAMAGE, UPG_NERVOUS_DAMAGE);

        tags.add(CardTags.STRIKE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        addToBot(new ApplyNervousAction(m, p, magicNumber));
        HopePower hope = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hope != null && hope.amount >= 1) {
            addToBot(new ReducePowerAction(p, p, HopePower.POWER_ID, 1));
            addToBot(new ApplyNervousAction(m, p, magicNumber));
        }
    }
}
