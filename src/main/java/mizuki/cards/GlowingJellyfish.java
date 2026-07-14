package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.powers.GlowingJellyfishPower;
import mizuki.util.CardStats;

public class GlowingJellyfish extends BaseCard {

    public static final String ID = makeID(GlowingJellyfish.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public GlowingJellyfish() {
        super(ID, info);
        setCostUpgrade(0);
        setMagic(1);
        setExhaust(true, false);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new GlowingJellyfishPower(p, magicNumber), magicNumber));
    }
}
