package mizuki.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;

import static mizuki.MizukiMod.makeID;

public class IncreaseMaxHealthPower extends BasePower{
    public static final String POWER_ID = makeID(IncreaseMaxHealthPower.class.getSimpleName());
    private static final AbstractPower.PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public IncreaseMaxHealthPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, owner, amount);
    }

    @Override
    public void onVictory() {
        AbstractDungeon.player.increaseMaxHp(amount, true);
    }

    @Override
    public void updateDescription()  {
        this.description =  DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }
}
