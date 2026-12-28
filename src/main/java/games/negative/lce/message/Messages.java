package games.negative.lce.message;

import gg.moonrise.engine.message.Message;
import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

@UtilityClass
public class Messages {

    public Message KNOCKBACK_DISABLED = Message.of(
            "<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <red>Custom knockback handling is disabled.</red>"
    );

    public Message KNOCKBACK_PROMPT = Message.of(
            "<dark_gray><st>----------------------------------------</st></dark_gray>",
            "<color:#37abad><b>Knockback Values</b></color>",
            " ",
            "<aqua>X:</aqua> <white><x></white>",
            "<aqua>Y:</aqua> <white><y></white>",
            "<aqua>Z:</aqua> <white><z></white><aqua></aqua>",
            "<dark_gray><st>----------------------------------------</st></dark_gray>"
    );

    public Message KNOCKBACK_NUMBER_FORMAT_EXCEPTION = Message.of(
            "<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <red>Invalid number \"<yellow><number></yellow>\".</red>"
    );

    public Message KNOCKBACK_SUCCESS = Message.of(
            "<dark_gray><st>----------------------------------------</st></dark_gray>",
            "<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <green>Knockback values set to:</green>",
            " ",
            "<aqua>X:</aqua> <white><x></white>",
            "<aqua>Y:</aqua> <white><y></white>",
            "<aqua>Z:</aqua> <white><z></white><aqua></aqua>",
            "<dark_gray><st>----------------------------------------</st></dark_gray>"
    );

    public Message PLAYER_ONLY = Message.of("<red>You cannot use this command as console.");

    public Message RELOADED = Message.of(
            "<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <gray>The configurations has been reloaded</gray>"
    );

    public Message SOUND_USAGE = Message.of("<red>Usage: <gray>/legacycombatexperience sound \\<sound> [volume] [pitch]");

    public Message SOUND_INVALID = Message.of("<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <red>Invalid sound</red>");

    public Message SOUND_PLAYED = Message.of(
            "<dark_gray>[<aqua>LCE</aqua>]</dark_gray> <gray>Played sound <white><sound></white></gray>"
    );

    /** A placeholder whose value is shown as typed, not read as MiniMessage. */
    public TagResolver.Single value(@NotNull String name, @NotNull String value) {
        return Placeholder.unparsed(name, value);
    }
}
