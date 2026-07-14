package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Mist extends BaseCard {
    public static final String ID = makeID(Mist.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ALL_ENEMY,
            1
    );

    private static final int DAMAGE = 5;
    private static final int NERVOUS = 3;
    private static final int UPG_NERVOUS = 1;

    public Mist() {
        super(ID, info);
        setDamage(DAMAGE);
        setMagic(NERVOUS, UPG_NERVOUS);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new DamageAllEnemiesAction(p, this.damage, DamageInfo.DamageType.NORMAL, AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
        for (AbstractMonster mo : (AbstractDungeon.getCurrRoom()).monsters.monsters) {
            addToBot(new ApplyNervousAction(mo, p, this.magicNumber));
        }
    }
}
