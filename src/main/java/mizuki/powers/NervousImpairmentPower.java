package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mizuki.actions.ApplyFrenzyAction;

import static mizuki.MizukiMod.makeID;
import static mizuki.util.MizukiConstants.*;

public class NervousImpairmentPower extends BasePower {
    public static final String POWER_ID = makeID(NervousImpairmentPower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public NervousImpairmentPower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, source, amount);
    }

    public void stackPower(int stackAmount) {
        super.stackPower(stackAmount);
        if (this.amount >= NERVOUS_IMPAIRMENT_THRESHOLD) {
            // Detonate: reset to 0, then resolve into a stack of Frenzy.
            AbstractDungeon.actionManager.addToTop(new ApplyFrenzyAction(this.owner));
            AbstractDungeon.actionManager.addToTop(new RemoveSpecificPowerAction(this.owner, this.owner, this));
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
    }
}