package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;
import mizuki.util.CardStats;

public class Defend extends BaseCard {
    public static final String ID = makeID(Defend.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.BASIC,
            CardTarget.SELF,
            1
    );

    private static final int BLOCK = 5;
    private static final int BLOCK_UPG = 2;
    private static final int NERVOUS_DMG_AND_HOPE_GAIN = 1;
    private static final int NERVOUS_DMG_AND_HOPE_GAIN_UPGRADE = 1;

    public Defend() {
        super(ID, info);

        setBlock(BLOCK, BLOCK_UPG);
        setMagic(NERVOUS_DMG_AND_HOPE_GAIN, NERVOUS_DMG_AND_HOPE_GAIN_UPGRADE);

        tags.add(CardTags.STARTER_DEFEND);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new ApplyNervousAction(p, p, this.magicNumber));
        addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, this.magicNumber)));
    }

}
