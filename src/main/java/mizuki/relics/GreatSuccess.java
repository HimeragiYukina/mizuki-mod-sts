package mizuki.relics;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;

import static mizuki.MizukiMod.makeID;

public class GreatSuccess extends BaseRelic {
    private static final String NAME = "GreatSuccess";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.UNCOMMON;
    private static final LandingSound SOUND = LandingSound.MAGICAL;

    private static final int HOPE = 2;

    public GreatSuccess() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + HOPE + this.DESCRIPTIONS[1];
    }

    public void updateDescription(AbstractPlayer.PlayerClass c) {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    @Override
    public void atBattleStart() {
        flash();
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new HopePower(AbstractDungeon.player, AbstractDungeon.player, HOPE), HOPE));
    }
}
