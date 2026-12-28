package games.negative.lce.listener.packet;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.EventManager;
import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import gg.moonrise.moss.spring.Disableable;
import gg.moonrise.moss.spring.Enableable;
import gg.moonrise.moss.spring.SpringComponent;

import java.util.ArrayList;
import java.util.List;

/**
 * Adds the packet listeners to the API of the packetevents server plugin. That plugin owns the API and every plugin
 * shares it, so this only adds listeners and takes the same ones out again.
 *
 * <p>The listeners are not beans: Spring reads the class file of every interface of a bean, and Paper does not let a
 * plugin read the class files of another plugin.
 */
@SpringComponent
public class PacketListenerRegistry implements Enableable, Disableable {

    private final List<PacketListener> listeners = List.of(
            new SoundPacketListener(), new ParticlePacketListener(), new BridgingPacketListener());
    private final List<PacketListenerCommon> registered = new ArrayList<>();

    @Override
    public void onEnable() {
        EventManager events = PacketEvents.getAPI().getEventManager();
        listeners.forEach(listener -> registered.add(events.registerListener(listener, PacketListenerPriority.NORMAL)));
    }

    @Override
    public void onDisable() {
        EventManager events = PacketEvents.getAPI().getEventManager();
        registered.forEach(events::unregisterListener);
        registered.clear();
    }
}
