package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mizuki.character.MizukiCharacter;
import mizuki.powers.NervousImpairmentPower;
import mizuki.util.CardStats;

public class Ripple extends BaseCard {
    public static final String ID = makeID(Ripple.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    private static final int BLOCK = 5;
    private static final int UPG_BLOCK = 2;

    public Ripple() {
        super(ID, info);

        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // this.block already includes Dexterity from applyPowers; add the converted NI on top.
        int converted = 0;
        AbstractPower ni = p.getPower(NervousImpairmentPower.POWER_ID);
        if (ni != null && ni.amount > 0) {
            converted = ni.amount;
        }
        addToBot(new GainBlockAction(p, p, this.block + converted));
        if (converted > 0) {
            addToBot(new RemoveSpecificPowerAction(p, p, NervousImpairmentPower.POWER_ID));
        }
    }
}
