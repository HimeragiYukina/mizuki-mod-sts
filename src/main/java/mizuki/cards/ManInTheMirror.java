package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.powers.NervousImpairmentPower;
import mizuki.util.CardStats;

public class ManInTheMirror extends BaseCard {
    public static final String ID = makeID(ManInTheMirror.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 1;
    private static final int HITS = 2;

    public ManInTheMirror() {
        super(ID, info);

        setDamage(DAMAGE, UPG_DAMAGE);

        setMagic(HITS);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int hits = this.magicNumber;
        if (m.getPower(NervousImpairmentPower.POWER_ID) != null) {
            hits++;
        }
        HopePower hope = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hope != null && hope.amount >= 1) {
            addToBot(new ReducePowerAction(p, p, HopePower.POWER_ID, 1));
            hits++;
        }
        for (int i = 0; i < hits; i++) {
            addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        }
    }
}
