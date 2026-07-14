package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.EvolutionAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class WayOfEvolution extends BaseCard {
    public static final String ID = makeID(WayOfEvolution.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.NONE,
            1
    );

    public WayOfEvolution() {
        super(ID, info);
        setCostUpgrade(0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster nothing) {
        addToBot(new EvolutionAction(this.upgraded));
    }
}
