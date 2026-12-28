package games.negative.lce.command;

import games.negative.lce.CombatPlugin;
import games.negative.lce.message.Messages;
import gg.moonrise.moss.spring.SpringComponent;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import lombok.RequiredArgsConstructor;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;

@SpringComponent
@RequiredArgsConstructor
public class CommandLCE implements PluginCommand {

    private static final List<String> SUBCOMMANDS = List.of("knockback", "kb", "reload", "sound");

    private final KnockbackCommand knockback;

    @Override
    public @NotNull String name() {
        return "legacycombatexperience";
    }

    @Override
    public @NotNull List<String> aliases() {
        return List.of("lce");
    }

    @Override
    public String permission() {
        return "lce.command";
    }

    @Override
    public void execute(@NotNull CommandSourceStack source, @NotNull String[] args) {
        if (args.length == 0) return;

        CommandSender sender = source.getSender();
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "reload" -> {
                CombatPlugin.instance().reload();
                Messages.RELOADED.send(sender);
            }
            case "knockback", "kb" -> withPlayer(sender, player -> knockback.execute(player, rest));
            case "sound" -> withPlayer(sender, player -> playSound(player, rest));
            default -> {
            }
        }
    }

    @Override
    public @NotNull Collection<String> suggest(@NotNull CommandSourceStack source, @NotNull String[] args) {
        String current = args.length == 0 ? "" : args[args.length - 1].toLowerCase(Locale.ROOT);
        return options(args).filter(option -> option.toLowerCase(Locale.ROOT).contains(current)).toList();
    }

    private @NotNull Stream<String> options(@NotNull String[] args) {
        if (args.length <= 1) return SUBCOMMANDS.stream();

        return switch (args[0].toLowerCase(Locale.ROOT)) {
            case "knockback", "kb" -> knockback.suggest(args.length - 1).stream();
            case "sound" -> args.length == 2 ? soundKeys() : Stream.empty();
            default -> Stream.empty();
        };
    }

    private static @NotNull Stream<String> soundKeys() {
        Registry<@NotNull Sound> registry = RegistryAccess.registryAccess().getRegistry(RegistryKey.SOUND_EVENT);
        return registry.stream().map(registry::getKey).filter(Objects::nonNull).map(NamespacedKey::toString);
    }

    private static void playSound(@NotNull Player player, @NotNull String[] args) {
        if (args.length == 0) {
            Messages.SOUND_USAGE.send(player);
            return;
        }

        NamespacedKey key = args[0].contains(":") ? NamespacedKey.fromString(args[0]) : null;
        Sound sound = key == null ? null : RegistryAccess.registryAccess().getRegistry(RegistryKey.SOUND_EVENT).get(key);
        if (sound == null) {
            Messages.SOUND_INVALID.send(player);
            return;
        }

        try {
            float volume = args.length > 1 ? Float.parseFloat(args[1]) : 1;
            float pitch = args.length > 2 ? Float.parseFloat(args[2]) : 1;
            player.playSound(player, sound, volume, pitch);
        } catch (NumberFormatException invalid) {
            Messages.SOUND_USAGE.send(player);
            return;
        }

        Messages.SOUND_PLAYED.send(player, Messages.value("sound", args[0]));
    }

    private static void withPlayer(@NotNull CommandSender sender, @NotNull Consumer<Player> action) {
        if (sender instanceof Player player) {
            action.accept(player);
        } else {
            Messages.PLAYER_ONLY.send(sender);
        }
    }
}
