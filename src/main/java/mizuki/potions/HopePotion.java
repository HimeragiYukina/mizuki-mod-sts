package mizuki.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mizuki.MizukiMod;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;

import static mizuki.MizukiMod.makeID;

public class HopePotion extends BasePotion {

    public static final String ID = makeID(HopePotion.class.getSimpleName());

    private static final int POTENCY = 6;
    // Hope's scarf gold (#E7F087).
    private static final Color LIQUID = new Color(0.906f, 0.941f, 0.529f, 1.0f);

    public HopePotion() {
        super(ID, POTENCY, PotionRarity.COMMON, PotionSize.BOTTLE, LIQUID, null, null);
        playerClass = MizukiCharacter.Meta.MIZUKI_CHARACTER;
        this.isThrown = false;
        this.targetRequired = false;
    }

    @Override
    public boolean canUse() {
        return AbstractDungeon.getCurrRoom() != null
                && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT
                && super.canUse();
    }

    @Override
    public void use(AbstractCreature target) {
        AbstractPlayer p = AbstractDungeon.player;
        addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, this.potency), this.potency));
    }

    @Override
    public String getDescription() {
        return potionStrings.DESCRIPTIONS[0] + this.potency + potionStrings.DESCRIPTIONS[1];
    }

    @Override
    public void addAdditionalTips() {
        tips.add(new PowerTip(MizukiMod.keywords.get("HopeKeyword").PROPER_NAME,
                MizukiMod.keywords.get("HopeKeyword").DESCRIPTION));
    }
}
