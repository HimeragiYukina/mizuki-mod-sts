package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import mizuki.character.MizukiCharacter;
import mizuki.powers.IncreaseMaxHealthPower;
import mizuki.util.CardStats;

public class CaerulaRitual extends BaseCard {

    public static final String ID = makeID(CaerulaRitual.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.ALL,
            1
    );

    private static final int RITUAL_STRENGTH = 3;
    private static final int UPG_RITUAL_STRENGTH = 3;

    public CaerulaRitual() {
        super(ID, info);
        setMagic(RITUAL_STRENGTH, UPG_RITUAL_STRENGTH);
        setCostUpgrade(0);
        setInnate(true);
        setEthereal(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (AbstractMonster mo : (AbstractDungeon.getCurrRoom()).monsters.monsters) {
            addToBot(new ApplyPowerAction(mo, p,
                    new StrengthPower(mo, this.magicNumber), this.magicNumber, true));
        }
        addToBot(new ApplyPowerAction(p, p, new IncreaseMaxHealthPower(p, magicNumber), magicNumber));
    }
}
