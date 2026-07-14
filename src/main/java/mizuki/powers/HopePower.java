package mizuki.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

import static mizuki.MizukiMod.makeID;

public class HopePower extends BasePower{

    public static final String POWER_ID = makeID(HopePower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public HopePower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, source, amount);
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
