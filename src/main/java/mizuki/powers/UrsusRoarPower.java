package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.GainStrengthPower;
import com.megacrit.cardcrawl.powers.LoseDexterityPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

import static mizuki.MizukiMod.makeID;

public class UrsusRoarPower extends BasePower {
    public static final String POWER_ID = makeID(UrsusRoarPower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = true;

    private final int statValue;

    public UrsusRoarPower(AbstractCreature owner, int turns, int statValue) {
        super(POWER_ID, TYPE, TURN_BASED, owner, turns);
        this.statValue = statValue;
    }

    @Override
    public void atStartOfTurn() {
        if (this.amount <= 0) return;
        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (mo.isDeadOrEscaped()) continue;
            addToBot(new ApplyPowerAction(mo, this.owner, new StrengthPower(mo, -statValue), -statValue, true));
            addToBot(new ApplyPowerAction(mo, this.owner, new DexterityPower(mo, -statValue), -statValue, true));
            addToBot(new ApplyPowerAction(mo, this.owner, new GainStrengthPower(mo, statValue), statValue, true));
            addToBot(new ApplyPowerAction(mo, this.owner, new LoseDexterityPower(mo, -statValue), -statValue, true));
        }
        this.amount -= 1;
        if (this.amount <= 0) {
            addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, POWER_ID));
        }
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }
}
