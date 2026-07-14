package mizuki.cards;

import com.megacrit.cardcrawl.actions.common.ObtainPotionAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.MizukiMod;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class Bartending extends BaseCard {

    public static final String ID = makeID(Bartending.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public Bartending() {
        super(ID, info);
        setCostUpgrade(0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer abstractPlayer, AbstractMonster abstractMonster) {
        addToBot(new ObtainPotionAction(MizukiMod.getRandomMizukiPotion()));
    }
}
