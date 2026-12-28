package games.negative.lce.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/** A command that {@link CommandRegistry} registers. */
public interface PluginCommand extends BasicCommand {

    @NotNull String name();

    default @NotNull List<String> aliases() {
        return List.of();
    }
}
