package mizuki.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.actions.ApplySelfRegenAction;
import mizuki.character.MizukiCharacter;
import mizuki.util.CardStats;

public class SelfRegen extends BaseCard {
    public static final String ID = makeID(SelfRegen.class.getSimpleName());
    private static final CardStats info = new CardStats(
            MizukiCharacter.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.BASIC,
            CardTarget.SELF,
            1
    );

    private static final int CONVERT_CAP = 3;
    private static final int UPG_CONVERT_CAP = 2;

    public SelfRegen() {
        super(ID, info);

        setMagic(CONVERT_CAP, UPG_CONVERT_CAP);

        setExhaust(true);

        tags.add(CardTags.HEALING);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplySelfRegenAction(p, p, this.magicNumber));
    }
}
