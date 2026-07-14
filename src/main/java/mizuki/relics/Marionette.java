package mizuki.relics;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mizuki.character.MizukiCharacter;

import static mizuki.MizukiMod.makeID;

public class Marionette extends BaseRelic {
    private static final String NAME = "Marionette";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.UNCOMMON;
    private static final LandingSound SOUND = LandingSound.CLINK;

    // Bonus HP loss dealt when an enemy's Nervous Impairment detonates;
    // applied from ApplyNervousAction's threshold branch.
    public static final int DETONATION_BONUS_DAMAGE = 7;

    public Marionette() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(2);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + DETONATION_BONUS_DAMAGE + this.DESCRIPTIONS[1];
    }

    public void updateDescription(AbstractPlayer.PlayerClass c) {
        this.description = getUpdatedDescription();
        this.tips.clear();
        this.tips.add(new PowerTip(this.name, this.description));
        initializeTips();
    }

    // Called from both Nervous Impairment detonation sites
    // (ApplyNervousAction for fresh applications, NervousImpairmentPower.stackPower for stacking).
    public static void onDetonation(AbstractCreature owner) {
        if (owner instanceof AbstractMonster && AbstractDungeon.player != null && AbstractDungeon.player.hasRelic(ID)) {
            AbstractDungeon.player.getRelic(ID).flash();
            AbstractDungeon.actionManager.addToTop(new DamageAction(owner,
                    new DamageInfo(AbstractDungeon.player, DETONATION_BONUS_DAMAGE, DamageInfo.DamageType.HP_LOSS),
                    AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        }
    }
}
