package mizuki.powers;

import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static mizuki.MizukiMod.makeID;

public class ChildhoodsEndPower extends BasePower {

    public static final String POWER_ID = makeID(ChildhoodsEndPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public ChildhoodsEndPower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    @Override
    public float atDamageReceive(float damage, DamageInfo.DamageType damageType) {
        return damage / 2.0f;
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
