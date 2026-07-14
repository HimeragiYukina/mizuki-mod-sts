package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class FleshMutation extends BaseCard {
    public static final String ID = makeID(FleshMutation.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 6;
    private static final int GROWTH = 2;
    private static final int UPG_GROWTH = 1;

    public FleshMutation() {
        super(ID, info);

        setDamage(DAMAGE);

        setMagic(GROWTH, UPG_GROWTH);
        setCustomVar("ni", 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        addToBot(new ApplyNervousAction(m, p, this.customVar("ni")));
        // Rampage-style: the growth persists on this combat copy only.
        this.baseDamage += this.magicNumber;
        setCustomVar("ni", this.customVarBase("ni") + 1, 0);
        this.applyPowers();
        initializeDescription();
    }
}
