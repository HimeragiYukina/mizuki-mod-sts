package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveAllBlockAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.RegenPower;

import static mizuki.MizukiMod.makeID;

public class DeterminationPower  extends BasePower {

    public static final String POWER_ID = makeID(mizuki.powers.DeterminationPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public DeterminationPower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    private  static final int REGENS_PER_TURN = 3;

    @Override
    public void atStartOfTurn() {
        addToTop(new ApplyPowerAction(this.owner, this.owner, new RegenPower(this.owner, REGENS_PER_TURN)));
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if(isPlayer && this.owner.isPlayer) {
            addToTop(new RemoveAllBlockAction(this.owner, this.owner));
            addToTop(new ReducePowerAction(this.owner, this.owner, HopePower.POWER_ID, 1));
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + REGENS_PER_TURN + DESCRIPTIONS[1];
    }

}
