package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.RegenPower;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class FastRegen extends BaseCard {
    public static final String ID = makeID(FastRegen.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    private static final int REGEN = 4;
    private static final int UPG_REGEN = 1;

    public FastRegen() {
        super(ID, info);

        setMagic(REGEN, UPG_REGEN);
        setExhaust(true);

        tags.add(CardTags.HEALING);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new RegenPower(AbstractDungeon.player, magicNumber)));
    }
}
