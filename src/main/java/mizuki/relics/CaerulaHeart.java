package mizuki.relics;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import mizuki.actions.ApplyNervousAction;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class CaerulaHeart extends BaseRelic {
    private static final String NAME = "CaerulaHeart";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.BOSS;
    private static final LandingSound SOUND = LandingSound.MAGICAL;

    private static final int NERVOUS_PER_COMBAT = 4;

    public CaerulaHeart() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + NERVOUS_PER_COMBAT + this.DESCRIPTIONS[1];
    }

    public void updateDescription(AbstractPlayer.PlayerClass c) {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    @Override
    public void onEquip() {
        ++AbstractDungeon.player.energy.energyMaster;
    }

    @Override
    public void onUnequip() {
        --AbstractDungeon.player.energy.energyMaster;
    }

    @Override
    public void atBattleStart() {
        flash();
        addToBot(new ApplyNervousAction(AbstractDungeon.player, AbstractDungeon.player, NERVOUS_PER_COMBAT));
    }
}
