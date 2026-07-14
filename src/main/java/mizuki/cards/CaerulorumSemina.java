package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.CountertransferencePower;
import mizuki.util.CardStats;

public class CaerulorumSemina extends BaseCard {

    public static final String ID = makeID(CaerulorumSemina.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            AbstractCard.CardTarget.ALL_ENEMY,
            1
    );

    public CaerulorumSemina() {
        super(ID, info);
        setMagic(5, 5);
        setExhaust(true);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        for (AbstractMonster mo : (AbstractDungeon.getCurrRoom()).monsters.monsters) {
            addToBot(new ApplyPowerAction(mo, p,
                    new CountertransferencePower(mo, p, this.magicNumber), this.magicNumber, true));
        }
    }
}
