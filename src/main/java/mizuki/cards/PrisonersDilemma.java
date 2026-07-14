package mizuki.cards;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ConstrictedPower;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class PrisonersDilemma extends BaseCard{
    public static final String ID = makeID(PrisonersDilemma.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );

    private static final int DAMAGE = 8;
    private static final int UPG_DAMAGE = 2;
    private static final int MAGIC = 2;
    private static final int UPG_MAGIC = 2;

    public PrisonersDilemma(){
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(MAGIC, UPG_MAGIC);
    }

    @Override
    public void use(AbstractPlayer player, AbstractMonster targetMonster) {

        addToBot(new DamageAction(targetMonster, new DamageInfo(player, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        addToBot(new ApplyPowerAction(targetMonster, player, new ConstrictedPower(targetMonster, player, magicNumber), magicNumber));

        AbstractMonster randomMonster = AbstractDungeon.getMonsters().getRandomMonster(targetMonster, true, AbstractDungeon.cardRandomRng);
        if(randomMonster!=null) {
            addToBot(new DamageAction(randomMonster, new DamageInfo(player, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_VERTICAL));
            addToBot(new ApplyPowerAction(randomMonster, player, new ConstrictedPower(randomMonster, player, magicNumber), magicNumber));
        }
    }
}
