package mizuki.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import mizuki.powers.HopePower;

public class ResistanceAction extends AbstractGameAction {

    private final int damage;
    private final int damageRatio;

    public ResistanceAction(AbstractCreature target, AbstractCreature source, int damage, int damageRatio) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.POWER;
        this.duration = Settings.ACTION_DUR_FAST;
        this.damage = damage;
        this.damageRatio = damageRatio;
    }

    public void update() {
        AbstractCreature p = this.source;
        AbstractCreature m = this.target;

        addToTop(new DamageAction(m, new DamageInfo(p, this.damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.SLASH_VERTICAL));

        HopePower hopePower = (HopePower) p.getPower(HopePower.POWER_ID);
        if (hopePower != null) {
            int hopeAmount = hopePower.amount;
            int additionalDamage = hopeAmount * this.damageRatio;
            addToTop(new DamageAction(m, new DamageInfo(p, additionalDamage, DamageInfo.DamageType.NORMAL),
                    AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
            addToTop(new RemoveSpecificPowerAction(p, p, HopePower.POWER_ID));
        }
        isDone = true;
    }
}
