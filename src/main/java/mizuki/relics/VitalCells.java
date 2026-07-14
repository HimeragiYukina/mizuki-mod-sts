package mizuki.relics;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.powers.RegenPower;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class VitalCells extends BaseRelic {
    private static final String NAME = "VitalCells";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.COMMON;
    private static final LandingSound SOUND = LandingSound.FLAT;

    private static final int REGEN = 1;

    public VitalCells() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + REGEN + this.DESCRIPTIONS[1];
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
                new RegenPower(AbstractDungeon.player, REGEN), REGEN));
    }
}
