package games.negative.lce;

import games.negative.lce.config.ConfigManager;
import games.negative.lce.flag.FlagHandler;
import gg.moonrise.engine.paper.PaperPlugin;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public final class CombatPlugin extends PaperPlugin {

    private static CombatPlugin instance;

    public static NamespacedKey LEGACY_COMBAT_SPEED;
    public static NamespacedKey LEGACY_WEAPON;

    private ConfigManager configurations;

    private FlagHandler handler = null;

    @Override
    public void onLoad() {
        instance = this;

        LEGACY_WEAPON = new NamespacedKey(this, "legacy_weapon");
        LEGACY_COMBAT_SPEED = new NamespacedKey(this, "legacy_combat_speed");

        super.onLoad();
        configurations = CONTEXT.getBean(ConfigManager.class);

        // WorldGuard accepts flags only before it is enabled.
        if (getServer().getPluginManager().getPlugin("WorldGuard") != null) handler = new FlagHandler();
    }

    @NotNull
    public ConfigManager getConfigurations() {
        return configurations;
    }

    @CheckReturnValue
    public Optional<FlagHandler> getFlagHandler() {
        return Optional.ofNullable(handler);
    }

    @NotNull
    public static CombatPlugin instance() {
        return instance;
    }

    @NotNull
    public static ConfigManager configs() {
        return instance().getConfigurations();
    }

    @CheckReturnValue
    public static Optional<FlagHandler> flagHandler() {
        return instance().getFlagHandler();
    }

}
