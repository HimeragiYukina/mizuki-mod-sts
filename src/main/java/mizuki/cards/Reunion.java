package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Reunion extends BaseCard {

    public static final String ID = makeID(Reunion.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    private static final int MAGIC = 1;
    private static final int UPG_MAGIC = 1;

    public Reunion() {
        super(ID, info);
        setMagic(MAGIC, UPG_MAGIC);
        setCustomVar("selfni", 2, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new DrawCardAction(this.magicNumber));
        addToBot(new GainEnergyAction(this.magicNumber));
        addToBot(new ApplyNervousAction(p, p, customVar("selfni")));
    }
}
