package mizuki.relics;


import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.vfx.ObtainPotionEffect;
import mizuki.character.MizukiCharacter;
import mizuki.potions.NervousImpairmentPotion;

import static mizuki.MizukiMod.makeID;

public class CaerulaArborRelic extends BaseRelic {
    public static final int MIZUKI_CA_STR = 1;
    public static final int MIZUKI_CA_MAX_HEALTH_ADD = 3;
    private static final String NAME = "CaerulaArborRelic"; //The name will be used for determining the image file as well as the ID.
    public static final String ID = makeID(NAME); //This adds the mod's prefix to the relic ID, resulting in modID:MyRelic
    private static final RelicTier RARITY = RelicTier.STARTER; //Mizuki's starting relic (初始遗物).
    private static final LandingSound SOUND = LandingSound.CLINK; //The sound played when the relic is clicked.
    private int hp_recorder;
    public CaerulaArborRelic() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + MIZUKI_CA_MAX_HEALTH_ADD + this.DESCRIPTIONS[1];
    }

    public void updateDescription(AbstractPlayer.PlayerClass c) {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    public void atBattleStart() {
        hp_recorder = AbstractDungeon.player.currentHealth;
    }

    public void onVictory() {
        if (hp_recorder <= AbstractDungeon.player.currentHealth) {
            AbstractDungeon.player.increaseMaxHp(MIZUKI_CA_MAX_HEALTH_ADD, true);
        }
    }

    public void onEquip() {
        AbstractDungeon.effectsQueue.add(new ObtainPotionEffect(new NervousImpairmentPotion()));
    }

}
