package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class LightTouch extends BaseCard {
    public static final String ID = makeID(LightTouch.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            0
    );

    private static final int DAMAGE = 2;
    private static final int UPG_DAMAGE = 2;
    private static final int NERVOUS_DAMAGE = 1;
    private static final int DRAW = 1;

    public LightTouch() {
        super(ID, info);

        setDamage(DAMAGE, UPG_DAMAGE);

        setMagic(NERVOUS_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.NONE));
        addToBot(new ApplyNervousAction(m, p, magicNumber));
        addToBot(new DrawCardAction(p, DRAW));
    }
}
