package mizuki.util;

import com.evacipated.cardcrawl.modthespire.lib.SpireConfig;
import mizuki.MizukiMod;

import java.io.IOException;
import java.util.Properties;

/**
 * Persistent mod settings, stored via ModTheSpire's SpireConfig
 * (saved to the ModTheSpire preferences folder as mizuki/config.properties).
 */
public class ModConfig {
    private static final String KEY_LOCK_CONTENT = "lockContentToMizuki";

    private static SpireConfig config;

    public static void load() {
        try {
            Properties defaults = new Properties();
            defaults.setProperty(KEY_LOCK_CONTENT, Boolean.toString(false));
            config = new SpireConfig(MizukiMod.modID, "config", defaults);
        } catch (IOException e) {
            MizukiMod.logger.error("Failed to load mod config, using defaults.", e);
        }
    }

    /**
     * When true, characters other than Mizuki can no longer obtain this mod's
     * cards through any-color sources (Prismatic Shard, Foreign Influence) or
     * the Diverse modifier. Relics, potions, and events are always Mizuki-only
     * regardless of this setting.
     */
    public static boolean isContentLockedToMizuki() {
        return config != null && config.getBool(KEY_LOCK_CONTENT);
    }

    public static void setContentLockedToMizuki(boolean value) {
        if (config == null)
            return;
        config.setBool(KEY_LOCK_CONTENT, value);
        try {
            config.save();
        } catch (IOException e) {
            MizukiMod.logger.error("Failed to save mod config.", e);
        }
    }
}
