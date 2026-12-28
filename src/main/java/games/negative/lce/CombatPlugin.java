package games.negative.lce;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.EventManager;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import games.negative.alumina.AluminaPlugin;
import games.negative.alumina.util.PluginUtil;
import games.negative.lce.command.CommandGiveBlockHittingSword;
import games.negative.lce.command.CommandLCE;
import games.negative.lce.config.ConfigManager;
import games.negative.lce.flag.FlagHandler;
import games.negative.lce.listener.LegacyPhysicsListener;
import games.negative.lce.listener.packet.BridgingPacketListener;
import games.negative.lce.listener.packet.ParticlePacketListener;
import games.negative.lce.listener.packet.SoundPacketListener;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class CombatPlugin extends AluminaPlugin {

    private static CombatPlugin instance;

    public static NamespacedKey LEGACY_COMBAT_SPEED;
    public static NamespacedKey LEGACY_WEAPON;

    private final List<PacketListenerCommon> packetListeners = new ArrayList<>();

    private ConfigManager configurations;

    private FlagHandler handler = null;

    @Override
    public void load() {
        instance = this;

        LEGACY_WEAPON = new NamespacedKey(this, "legacy_weapon");
        LEGACY_COMBAT_SPEED = new NamespacedKey(this, "legacy_combat_speed");

        // The packetevents server plugin owns the API that every plugin shares: only add listeners to it.
        EventManager events = PacketEvents.getAPI().getEventManager();
        packetListeners.add(events.registerListener(new SoundPacketListener(), PacketListenerPriority.NORMAL));
        packetListeners.add(events.registerListener(new ParticlePacketListener(), PacketListenerPriority.NORMAL));
        packetListeners.add(events.registerListener(new BridgingPacketListener(), PacketListenerPriority.NORMAL));

        if (PluginUtil.hasPlugin("WorldGuard")) handler = new FlagHandler();

    }

    @Override
    public void enable() {
        configurations = new ConfigManager(this);

        registerCommand(new CommandGiveBlockHittingSword());
        registerCommand(new CommandLCE());
        registerListener(new LegacyPhysicsListener());
    }

    public void reload() {
        configurations.reload();
    }

    @Override
    public void disable() {
        EventManager events = PacketEvents.getAPI().getEventManager();
        packetListeners.forEach(events::unregisterListener);
        packetListeners.clear();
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
