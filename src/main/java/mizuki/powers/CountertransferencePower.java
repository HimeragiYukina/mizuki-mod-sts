package mizuki.powers;

import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

import static mizuki.MizukiMod.makeID;

public class CountertransferencePower extends BasePower{
    public static final String POWER_ID = makeID(CountertransferencePower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public CountertransferencePower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, source, amount);
    }

    @Override
    public void onDeath() {
        addToTop(new HealAction(source, source, (int)(source.maxHealth * this.amount / 100.0F)));
    }

    @Override
    public void updateDescription()  {
        this.description =  DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }
}
