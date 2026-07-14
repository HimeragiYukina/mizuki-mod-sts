package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.RegenPower;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class Crystallize extends BaseCard {
    public static final String ID = makeID(Crystallize.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );

    private static final int BLOCK = 5;
    private static final int UPG_BLOCK = 2;
    private static final int REGEN = 1;
    private static final int UPG_REGEN = 1;

    public Crystallize() {
        super(ID, info);

        setBlock(BLOCK, UPG_BLOCK);

        setMagic(REGEN, UPG_REGEN);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int regen = this.magicNumber;
        HopePower hope = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hope != null && hope.amount >= 1) {
            addToBot(new ReducePowerAction(p, p, HopePower.POWER_ID, 1));
            regen += 2;
        }
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new ApplyPowerAction(p, p, new RegenPower(p, regen), regen));
    }
}
