package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import mizuki.powers.HopePower;

public class UmbrellaTipAction extends AbstractGameAction {

    private final int hopeDown;
    private final int damage;
    private final int damageUp;

    public UmbrellaTipAction(AbstractCreature target, AbstractCreature source, int hopeDown, int damage, int damageUp) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.POWER;
        this.duration = Settings.ACTION_DUR_FAST;
        this.hopeDown = hopeDown;
        this.damage = damage;
        this.damageUp = damageUp;
    }

    public void update() {
        AbstractCreature p = this.source;
        AbstractCreature m = this.target;
        int totalDamage = this.damage;
        HopePower hopePower = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hopePower != null) {
            int hopeAmount = hopePower.amount;
            if (hopeAmount >= hopeDown) {
                addToTop(new ReducePowerAction(p, p, HopePower.POWER_ID, hopeDown));
                totalDamage += this.damageUp;
            }
        }
        addToTop(new DamageAction(m, new DamageInfo(p, totalDamage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
        isDone = true;
    }
}
