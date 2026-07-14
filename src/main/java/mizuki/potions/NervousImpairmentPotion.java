package mizuki.potions;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mizuki.MizukiMod;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class NervousImpairmentPotion extends BasePotion {

    public static final String ID = makeID(NervousImpairmentPotion.class.getSimpleName());

    public NervousImpairmentPotion() {
        super(ID, 5, PotionRarity.COMMON, PotionSize.SPHERE, PotionColor.BLUE);
        playerClass = MizukiCharacter.Meta.MIZUKI_CHARACTER;
        this.isThrown = true;
        this.targetRequired = true;
    }

    @Override
    public String getDescription() {
        return potionStrings.DESCRIPTIONS[0] + this.potency + potionStrings.DESCRIPTIONS[1];
    }

    @Override
    public void use(AbstractCreature target) {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
            AbstractPlayer source = AbstractDungeon.player;
            int amount = this.potency;
            addToBot(new ApplyNervousAction(target, source, amount));
        }
    }

    @Override
    public void addAdditionalTips() {
        //Adding a tooltip for Strength
        tips.add(new PowerTip(MizukiMod.keywords.get("NervousImpairmentKeyword").PROPER_NAME, MizukiMod.keywords.get("NervousImpairmentKeyword").DESCRIPTION));
    }
}
