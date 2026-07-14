package mizuki.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

import static mizuki.MizukiMod.makeID;

/**
 * Permanent stacking debuff applied each time Nervous Impairment detonates.
 * The on-gain HP loss and the first-time stun are handled by
 * {@link mizuki.actions.ApplyFrenzyAction}; this power is the visible marker
 * whose stack count tracks how many times the bearer has detonated.
 */
public class FrenzyPower extends BasePower {
    public static final String POWER_ID = makeID(FrenzyPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public FrenzyPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
