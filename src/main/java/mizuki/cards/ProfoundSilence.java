package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class ProfoundSilence extends BaseCard{
    public static final String ID = makeID(ProfoundSilence.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.ALL_ENEMY,
            3
    );

    private static final int NERVOUS_DAMAGE = 10;
    private static final int UPG_NERVOUS_DAMAGE = 2;

    public ProfoundSilence() {
        super(ID, info);
        setMagic(NERVOUS_DAMAGE, UPG_NERVOUS_DAMAGE);
        setExhaust(true);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        for (AbstractMonster mo : (AbstractDungeon.getCurrRoom()).monsters.monsters) {
            addToBot(new ApplyNervousAction(mo,p,this.magicNumber));
        }
    }
}
