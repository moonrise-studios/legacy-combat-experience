package games.negative.lce.util;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import games.negative.lce.CombatPlugin;
import games.negative.lce.flag.FlagHandler;
import lombok.experimental.UtilityClass;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@UtilityClass
public class WGUtil {

    public boolean testCombatFlag(@NotNull Player player) {
        FlagHandler handler = CombatPlugin.flagHandler().orElse(null);
        if (handler == null) return false;

        Location location = BukkitAdapter.adapt(player.getLocation());

        StateFlag flag = handler.flag().orElse(null);
        if (flag == null) return false;

        LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);

        RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        return container.createQuery().testState(location, localPlayer, flag);
    }

    public boolean testCombatFlag(org.bukkit.Location location) {
        FlagHandler handler = CombatPlugin.flagHandler().orElse(null);
        if (handler == null) return false;

        Location loc = BukkitAdapter.adapt(location);

        StateFlag flag = handler.flag().orElse(null);
        if (flag == null) return false;

        RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        return container.createQuery().testState(loc, null, flag);
    }

}
