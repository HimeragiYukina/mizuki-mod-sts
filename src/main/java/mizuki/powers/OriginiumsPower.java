package mizuki.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static mizuki.MizukiMod.makeID;

public class OriginiumsPower extends BasePower {

    public static final String POWER_ID = makeID(OriginiumsPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public OriginiumsPower(AbstractCreature owner) {
        super(POWER_ID, TYPE, TURN_BASED, owner, -1);
    }

    @Override
    public float atDamageGive(float damage, DamageInfo.DamageType type) {
        if (type == DamageInfo.DamageType.NORMAL) {
            return damage * 2.0f;
        }
        return damage;
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        addToTop(new DamageAction(this.owner, new DamageInfo(this.owner, 3, DamageInfo.DamageType.HP_LOSS),
                AbstractGameAction.AttackEffect.POISON));
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }
}
