package mizuki.cards;

import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

import java.util.ArrayList;

public class CRT extends BaseCard {

    public static final String ID = makeID(CRT.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1
    );

    public CRT() {
        super(ID, info);
        setCostUpgrade(0);
        setExhaust(true);
        setEthereal(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster mTarget) {
        // cardsPlayedThisTurn already contains the card currently resolving, so the
        // last entry is this CRT itself. Walk backwards past every CRT (this one,
        // and any CRT replayed earlier — copying those would chain replays forever).
        ArrayList<AbstractCard> played = AbstractDungeon.actionManager.cardsPlayedThisTurn;
        AbstractCard last = null;
        for (int i = played.size() - 1; i >= 0; i--) {
            AbstractCard c = played.get(i);
            if (!ID.equals(c.cardID)) {
                last = c;
                break;
            }
        }
        if (last == null) return;
        AbstractCard copy = last.makeStatEquivalentCopy();
        copy.purgeOnUse = true;
        // randomTarget=true so replayed ENEMY-target cards pick a target instead of
        // fizzling on a null monster.
        addToBot(new NewQueueCardAction(copy, true, true, true));
    }
}
