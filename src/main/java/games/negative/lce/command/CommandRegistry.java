package games.negative.lce.command;

import gg.moonrise.moss.spring.Enableable;
import gg.moonrise.moss.spring.SpringComponent;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

/**
 * Registers the commands through Paper itself. The engine's registry needs Cloud, which does not work on Paper 26.4,
 * so the build leaves it out of the jar.
 */
@SpringComponent
@RequiredArgsConstructor
public class CommandRegistry implements Enableable {

    private final JavaPlugin plugin;
    private final List<PluginCommand> commands;

    @Override
    public void onEnable() {
        plugin.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> commands.forEach(
                command -> event.registrar().register(command.name(), command.aliases(), command)));
    }
}
