package mizuki.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.powers.RegenPower;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mizuki.MizukiMod;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;

import static mizuki.MizukiMod.makeID;

public class RegenPotion extends BasePotion {

    public static final String ID = makeID(RegenPotion.class.getSimpleName());

    private static final int POTENCY = 4;
    private static final int HOPE = 2;
    // Vitality green.
    private static final Color LIQUID = new Color(0.40f, 0.85f, 0.45f, 1.0f);

    public RegenPotion() {
        super(ID, POTENCY, PotionRarity.COMMON, PotionSize.JAR, LIQUID, null, null);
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

    // Scales the flat Hope by the same factor Sacred Bark applies to potency
    // (this.potency is basePotency, or 2x basePotency with Sacred Bark).
    // AbstractPotion's constructor calls initializeData() before BasePotion sets
    // basePotency, so guard the divide during that first (throwaway) pass.
    private int getHope() {
        if (this.basePotency == 0) {
            return HOPE;
        }
        return HOPE * this.potency / this.basePotency;
    }

    @Override
    public void use(AbstractCreature target) {
        AbstractPlayer p = AbstractDungeon.player;
        int hope = getHope();
        addToBot(new ApplyPowerAction(p, p, new RegenPower(p, this.potency), this.potency));
        addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, hope), hope));
    }

    @Override
    public String getDescription() {
        return potionStrings.DESCRIPTIONS[0] + this.potency + potionStrings.DESCRIPTIONS[1]
                + getHope() + potionStrings.DESCRIPTIONS[2];
    }

    @Override
    public void addAdditionalTips() {
        tips.add(new PowerTip(MizukiMod.keywords.get("HopeKeyword").PROPER_NAME,
                MizukiMod.keywords.get("HopeKeyword").DESCRIPTION));
    }
}
