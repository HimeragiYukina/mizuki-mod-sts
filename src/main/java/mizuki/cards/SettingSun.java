package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mizuki.character.MizukiCharacter;
import mizuki.powers.NervousImpairmentPower;
import mizuki.util.CardStats;

public class SettingSun extends BaseCard {
    public static final String ID = makeID(SettingSun.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );

    private static final int HEAL_PER_NERVOUS = 1;
    private static final int UPG_HEAL_PER_NERVOUS = 1;

    public SettingSun() {
        super(ID, info);

        setMagic(HEAL_PER_NERVOUS, UPG_HEAL_PER_NERVOUS);

        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractPower po = p.getPower(NervousImpairmentPower.POWER_ID);
        if (po != null && po.amount > 0) {
            int heal = po.amount * this.magicNumber;
            addToBot(new RemoveSpecificPowerAction(p, p, NervousImpairmentPower.POWER_ID));
            addToBot(new HealAction(p, p, heal));
        }
    }
}
