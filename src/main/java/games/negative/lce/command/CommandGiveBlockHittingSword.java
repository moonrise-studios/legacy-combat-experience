package games.negative.lce.command;

import games.negative.lce.CombatPlugin;
import games.negative.lce.message.Messages;
import gg.moonrise.moss.spring.SpringComponent;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.datacomponent.DataComponentBuilder;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

@SpringComponent
public class CommandGiveBlockHittingSword implements PluginCommand {

    @Override
    public @NotNull String name() {
        return "giveblockhittingsword";
    }

    @Override
    public String permission() {
        return "combat.command.giveblockhittingsword";
    }

    @Override
    public void execute(@NotNull CommandSourceStack source, @NotNull String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            Messages.PLAYER_ONLY.send(source.getSender());
            return;
        }

        ItemStack item = ItemStack.of(Material.DIAMOND_SWORD);
        item.setData(DataComponentTypes.CONSUMABLE, (DataComponentBuilder<Consumable>) () -> Consumable.consumable()
                .hasConsumeParticles(false)
                .consumeSeconds(Float.MAX_VALUE)
                .animation(ItemUseAnimation.BLOCK)
                .build());

        item.editMeta(meta -> {
            PersistentDataContainer container = meta.getPersistentDataContainer();
            container.set(CombatPlugin.LEGACY_WEAPON, PersistentDataType.BOOLEAN, true);

            meta.addAttributeModifier(Attribute.ATTACK_SPEED, new AttributeModifier(
                    CombatPlugin.LEGACY_COMBAT_SPEED, 20, AttributeModifier.Operation.ADD_NUMBER
            ));

            Material.DIAMOND_SWORD.getDefaultAttributeModifiers().forEach(meta::addAttributeModifier);
        });

        player.getInventory().addItem(item);

        player.playSound(player, Sound.ENTITY_ITEM_PICKUP, 1, 1);
    }
}
