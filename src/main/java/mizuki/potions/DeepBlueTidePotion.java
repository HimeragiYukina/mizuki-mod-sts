package mizuki.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mizuki.MizukiMod;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class DeepBlueTidePotion extends BasePotion {

    public static final String ID = makeID(DeepBlueTidePotion.class.getSimpleName());

    private static final int POTENCY = 5;
    // Cerulean tide (#007BA7).
    private static final Color LIQUID = new Color(0.0f, 0.482f, 0.655f, 1.0f);

    public DeepBlueTidePotion() {
        super(ID, POTENCY, PotionRarity.UNCOMMON, PotionSize.SPHERE, LIQUID, null, null);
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
        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (!mo.isDeadOrEscaped()) {
                addToBot(new ApplyNervousAction(mo, p, this.potency));
            }
        }
    }

    @Override
    public String getDescription() {
        return potionStrings.DESCRIPTIONS[0] + this.potency + potionStrings.DESCRIPTIONS[1];
    }

    @Override
    public void addAdditionalTips() {
        tips.add(new PowerTip(MizukiMod.keywords.get("NervousImpairmentKeyword").PROPER_NAME,
                MizukiMod.keywords.get("NervousImpairmentKeyword").DESCRIPTION));
    }
}
