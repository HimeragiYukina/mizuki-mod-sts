package mizuki.relics;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.helpers.PowerTip;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class FirstAidKitRelic extends BaseRelic {
    private static final String NAME = "FirstAidKitRelic";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.SHOP;
    private static final LandingSound SOUND = LandingSound.FLAT;

    private static final int HEAL_BONUS = 2;

    public FirstAidKitRelic() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + HEAL_BONUS + this.DESCRIPTIONS[1];
    }

    public void updateDescription(AbstractPlayer.PlayerClass c) {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    @Override
    public int onPlayerHeal(int healAmount) {
        if (healAmount > 0) {
            flash();
            return healAmount + HEAL_BONUS;
        }
        return healAmount;
    }
}
