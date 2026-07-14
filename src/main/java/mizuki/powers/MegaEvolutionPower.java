package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

import java.util.Objects;

import static mizuki.MizukiMod.makeID;

public class MegaEvolutionPower extends BasePower {

    public static final String POWER_ID = makeID(MegaEvolutionPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public MegaEvolutionPower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    @Override
    public void onApplyPower(AbstractPower power, AbstractCreature target, AbstractCreature source) {
        if (target.isPlayer) {
            if (Objects.equals(power.ID, NervousImpairmentPower.POWER_ID)) {
                addToTop(new GainEnergyAction(1));
            }
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
