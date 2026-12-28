package games.negative.lce.command;

import games.negative.lce.message.Messages;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandLCETest {

    private static final String PLAYER_ONLY = "You cannot use this command as console.";

    private final List<String> received = new ArrayList<>();
    private final CommandSourceStack console = consoleSource();
    private final CommandLCE command = new CommandLCE(new KnockbackCommand(null));

    @Test
    void keepsNameAliasAndPermission() {
        assertEquals("legacycombatexperience", command.name());
        assertEquals(List.of("lce"), command.aliases());
        assertEquals("lce.command", command.permission());
    }

    @Test
    void playerSubcommandsRefuseTheConsole() {
        for (String line : List.of("sound", "sound minecraft:entity.pig.ambient 1 1", "knockback", "kb 1 1 1", "SOUND")) {
            received.clear();
            command.execute(console, line.split(" "));
            assertEquals(List.of(PLAYER_ONLY), received, line);
        }
    }

    @Test
    void ignoresMissingAndUnknownSubcommands() {
        command.execute(console, new String[0]);
        command.execute(console, new String[]{"unknown"});

        assertEquals(List.of(), received);
    }

    @Test
    void suggestsSubcommandsThatContainTheInput() {
        assertEquals(List.of("knockback", "kb", "reload", "sound"), suggest());
        assertEquals(List.of("knockback", "kb"), suggest("K"));
        assertEquals(List.of("reload"), suggest("load"));
        assertEquals(List.of(), suggest("reload", ""));
        assertEquals(List.of(), suggest("sound", "minecraft:entity.pig.ambient", ""));
    }

    @Test
    void messagesShowTypedTextUnparsed() {
        assertEquals("Usage: /legacycombatexperience sound <sound> [volume] [pitch]",
                plain(Messages.SOUND_USAGE.asComponent()));
        assertEquals("[LCE] Invalid number \"<red>1\".",
                plain(Messages.KNOCKBACK_NUMBER_FORMAT_EXCEPTION.asComponent(Messages.value("number", "<red>1"))));
    }

    private @NotNull List<String> suggest(@NotNull String... args) {
        return List.copyOf(command.suggest(console, args));
    }

    private @NotNull CommandSourceStack consoleSource() {
        CommandSender sender = proxy(CommandSender.class, args -> {
            if (args != null) Arrays.stream(args).filter(Component.class::isInstance)
                    .map(Component.class::cast).map(CommandLCETest::plain).forEach(received::add);
            return null;
        });
        return proxy(CommandSourceStack.class, args -> sender);
    }

    private static @NotNull String plain(@NotNull Component component) {
        return PlainTextComponentSerializer.plainText().serialize(component);
    }

    private static <T> @NotNull T proxy(@NotNull Class<T> type, @NotNull Answer answer) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type},
                (proxy, method, args) -> answer.to(args)));
    }

    private interface Answer {
        Object to(Object[] args);
    }
}
