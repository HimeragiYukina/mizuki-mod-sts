package mizuki.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import mizuki.character.MizukiCharacter;
import mizuki.util.TextureLoader;

import static mizuki.MizukiMod.imagePath;
import static mizuki.MizukiMod.makeID;

public class FirstAidKitPotion extends BasePotion {

    public static final String ID = makeID(FirstAidKitPotion.class.getSimpleName());

    public static final int MAX_HP_POTENCY = 5;

    public FirstAidKitPotion() {
        super(ID, MAX_HP_POTENCY, PotionRarity.RARE, PotionSize.S, Color.BLUE, null, null);
        playerClass = MizukiCharacter.Meta.MIZUKI_CHARACTER;
        this.isThrown = false;
        this.targetRequired = false;
        setContainerImg(TextureLoader.getTexture(imagePath("potions/FirstAidKitPotion.png")));
        setLiquidImg(TextureLoader.getTexture(imagePath("potions/blank.png")));
        setOutlineImg(TextureLoader.getTexture(imagePath("potions/blank.png")));
        setHybridImg(TextureLoader.getTexture(imagePath("potions/blank.png")));
        setSpotsImg(TextureLoader.getTexture(imagePath("potions/blank.png")));
    }

    public void use(AbstractCreature target) {
        AbstractDungeon.player.increaseMaxHp((int) (AbstractDungeon.player.maxHealth * this.potency / 100.0F), true);
    }

    public boolean canUse() {
        return (AbstractDungeon.getCurrRoom()).event == null ||
                !((AbstractDungeon.getCurrRoom()).event instanceof com.megacrit.cardcrawl.events.shrines.WeMeetAgain);
    }

    @Override
    public String getDescription() {
        return potionStrings.DESCRIPTIONS[0] + this.potency + potionStrings.DESCRIPTIONS[1];
    }
}
