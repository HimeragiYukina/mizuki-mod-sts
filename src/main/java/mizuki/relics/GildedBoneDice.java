package mizuki.relics;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageRandomEnemyAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.PowerTip;
import mizuki.character.MizukiCharacter;
import mizuki.powers.HopePower;

import static mizuki.MizukiMod.makeID;

public class GildedBoneDice extends BaseRelic {
    private static final String NAME = "GildedBoneDice";
    public static final String ID = makeID(NAME);
    private static final RelicTier RARITY = RelicTier.COMMON;
    private static final LandingSound SOUND = LandingSound.CLINK;

    private static final int DAMAGE = 5;
    private static final int BLOCK = 5;
    private static final int HOPE = 1;

    public GildedBoneDice() {
        super(ID, NAME, MizukiCharacter.Meta.CARD_COLOR, RARITY, SOUND);
        requireDescriptions(4);
    }

    public String getUpdatedDescription() {
        return this.DESCRIPTIONS[0] + DAMAGE + this.DESCRIPTIONS[1] + BLOCK + this.DESCRIPTIONS[2] + HOPE + this.DESCRIPTIONS[3];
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
        AbstractPlayer p = AbstractDungeon.player;
        switch (AbstractDungeon.miscRng.random(2)) {
            case 0:
                addToBot(new DamageRandomEnemyAction(
                        new DamageInfo(p, DAMAGE, DamageInfo.DamageType.THORNS),
                        AbstractGameAction.AttackEffect.BLUNT_LIGHT));
                break;
            case 1:
                addToBot(new GainBlockAction(p, p, BLOCK));
                break;
            default:
                addToBot(new ApplyPowerAction(p, p, new HopePower(p, p, HOPE), HOPE));
                break;
        }
    }
}
