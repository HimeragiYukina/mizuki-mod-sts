package mizuki.patches;

import com.evacipated.cardcrawl.mod.stslib.powers.StunMonsterPower;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.exordium.TheGuardian;
import com.megacrit.cardcrawl.powers.AbstractPower;

@SpirePatch(clz = TheGuardian.class, method = "changeState")
public class GuardianStunPatch {
    @SpirePrefixPatch
    public static void beforeChange(TheGuardian __instance, String state) {
        if (!"Defensive Mode".equals(state) || __instance.intent != AbstractMonster.Intent.STUN) {
            return;
        }

        AbstractPower stun = __instance.getPower(StunMonsterPower.POWER_ID);
        if (stun instanceof StunMonsterPower) {
            // StSLib queues its snapshot, so it will see Close Up after changeState returns.
            // Only refresh an existing STUN intent: a pending first snapshot needs no help.
            stun.onInitialApplication();
        }
    }
}
