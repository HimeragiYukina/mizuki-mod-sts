package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Invitation extends BaseCard {

    public static final String ID = makeID(Invitation.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    private static final int NI = 5;
    private static final int BLOCK = 6;
    private static final int UPG_BLOCK = 3;

    public Invitation() {
        super(ID, info);
        setMagic(NI);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyNervousAction(m, p, this.magicNumber));
        addToBot(new GainBlockAction(p, p, this.block));
    }
}
