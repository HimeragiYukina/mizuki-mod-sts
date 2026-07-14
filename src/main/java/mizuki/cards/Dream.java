package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class Dream extends BaseCard {
    public static final String ID = makeID(Dream.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            AbstractCard.CardType.SKILL,
            AbstractCard.CardRarity.UNCOMMON,
            AbstractCard.CardTarget.SELF,
            0
    );

    private static final int BLOCK = 15;
    private static final int HP_LOSS = 4;

    public Dream() {
        super(ID, info);
        setBlock(BLOCK);
        setMagic(HP_LOSS);
        setExhaust(true);
        setSelfRetain(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int totalBlock = this.block;
        HopePower hope = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hope != null && hope.amount >= 1) {
            addToBot(new ReducePowerAction(p, p, HopePower.POWER_ID, 1));
            totalBlock += 5;
        }
        addToBot(new ApplyNervousAction(p, p, this.magicNumber));
        addToBot(new GainBlockAction(p, p, totalBlock));
    }

}
