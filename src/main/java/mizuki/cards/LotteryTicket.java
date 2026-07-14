package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageRandomEnemyAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class LotteryTicket extends BaseCard {

    public static final String ID = makeID(LotteryTicket.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2
    );

    public LotteryTicket() {
        super(ID, info);
        setExhaust(true, false);
        setDamage(20, 10);
        setBlock(10, 5);
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int randomNumber = AbstractDungeon.cardRandomRng.random(2);
        switch (randomNumber) {
            case 0:
                addToBot(new DamageRandomEnemyAction(new DamageInfo(p, this.damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
                break;
            case 1:
                addToBot(new GainBlockAction(p, this.block));
                break;
            case 2:
                addToBot(new DrawCardAction(this.magicNumber));
                break;
        }
    }
}
