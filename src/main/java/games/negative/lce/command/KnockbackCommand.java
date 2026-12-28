package games.negative.lce.command;

import games.negative.lce.config.ConfigManager;
import games.negative.lce.config.KnockbackConfig;
import games.negative.lce.message.Messages;
import games.negative.lce.struct.Vector;
import gg.moonrise.engine.util.NumberUtil;
import gg.moonrise.moss.spring.SpringComponent;
import io.papermc.paper.event.entity.EntityKnockbackEvent;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/** {@code /lce knockback}: shows or sets the knockback of a melee attack. */
@SpringComponent
@RequiredArgsConstructor
public class KnockbackCommand {

    private final ConfigManager configs;

    void execute(@NotNull Player player, @NotNull String[] args) {
        if (!configs.knockback().isEnabled()) {
            Messages.KNOCKBACK_DISABLED.send(player);
            return;
        }

        if (args.length != 3) {
            Messages.KNOCKBACK_PROMPT.send(player, values(knockbackValues()));
            return;
        }

        double[] axes = new double[3];
        for (int index = 0; index < axes.length; index++) {
            try {
                axes[index] = Double.parseDouble(args[index]);
            } catch (NumberFormatException invalid) {
                Messages.KNOCKBACK_NUMBER_FORMAT_EXCEPTION.send(player, Messages.value("number", args[index]));
                return;
            }
        }

        Vector updated = new Vector(axes[0], axes[1], axes[2]);
        configs.knockback().setKnockbackProfile(EntityKnockbackEvent.Cause.ENTITY_ATTACK, updated);
        configs.save();

        Messages.KNOCKBACK_SUCCESS.send(player, values(updated));
    }

    /**
     * The current value of an axis.
     *
     * @param position 1 for x, 2 for y and 3 for z
     * @return the value, or nothing for another position
     */
    @NotNull List<String> suggest(int position) {
        Vector vector = knockbackValues();

        return switch (position) {
            case 1 -> List.of(NumberUtil.decimalFormat(vector.x()));
            case 2 -> List.of(NumberUtil.decimalFormat(vector.y()));
            case 3 -> List.of(NumberUtil.decimalFormat(vector.z()));
            default -> List.of();
        };
    }

    private static @NotNull TagResolver.Single[] values(@NotNull Vector vector) {
        return new TagResolver.Single[]{
                Messages.value("x", NumberUtil.decimalFormat(vector.x())),
                Messages.value("y", NumberUtil.decimalFormat(vector.y())),
                Messages.value("z", NumberUtil.decimalFormat(vector.z()))
        };
    }

    private @NotNull Vector knockbackValues() {
        KnockbackConfig knockback = configs.knockback();
        Vector vector = knockback.getKnockback().get(EntityKnockbackEvent.Cause.ENTITY_ATTACK);
        if (vector != null) return vector;

        Vector initial = new Vector(1, 1, 1);
        knockback.setKnockbackProfile(EntityKnockbackEvent.Cause.ENTITY_ATTACK, initial);
        configs.save();
        return initial;
    }
}
