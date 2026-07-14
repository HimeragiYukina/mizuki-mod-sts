package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.RegenPower;

import static mizuki.MizukiMod.makeID;

public class EndlessLifePower  extends BasePower {

    public static final String POWER_ID = makeID(mizuki.powers.EndlessLifePower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public EndlessLifePower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    @Override
    public void onApplyPower(AbstractPower power, AbstractCreature target, AbstractCreature source) {
        if (target.isPlayer && target == this.owner && power.ID.equals(RegenPower.POWER_ID)) {
            addToTop(new ApplyPowerAction(target, target, new HopePower(target, target, 1)));
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }

}