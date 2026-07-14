package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.StrengthPower;
import mizuki.actions.ApplyNervousAction;

import static mizuki.MizukiMod.makeID;

public class ExaltationPower extends BasePower {

    public static final String POWER_ID = makeID(ExaltationPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    private static final int NERVOUS_PER_TURN = 3;

    public ExaltationPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }

    @Override
    public void atStartOfTurn() {
        addToBot(new ApplyPowerAction(this.owner, this.owner, new StrengthPower(this.owner, this.amount), this.amount));
        addToBot(new ApplyNervousAction(this.owner, this.owner, NERVOUS_PER_TURN));
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1] + NERVOUS_PER_TURN + DESCRIPTIONS[2];
    }
}
