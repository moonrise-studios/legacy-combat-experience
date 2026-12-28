package games.negative.lce.flag;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.CheckReturnValue;

import java.util.Optional;

@Slf4j
public class FlagHandler {

    private static final String FLAG_ID = "legacy-combat";

    private StateFlag flag;

    public FlagHandler() {
        FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();

        try {
            StateFlag flag = new StateFlag(FLAG_ID, false);
            registry.register(flag);
            this.flag = flag;

            log.info("WorldGuard integration success! You can use the legacy-combat flag in your regions.");
        } catch (FlagConflictException e) {
            Flag<?> existing = registry.get(FLAG_ID);
            if (existing instanceof StateFlag) {
                flag = (StateFlag) existing;
                log.info("WorldGuard integration success! You can use the legacy-combat flag in your regions.");
            } else {
                log.error("Another plugin registered a WorldGuard flag with the name 'legacy-combat' that is not a StateFlag. The WorldGuard integration will not work for this plugin.");
            }
        }
    }

    @CheckReturnValue
    public Optional<StateFlag> flag() {
        return Optional.ofNullable(flag);
    }
}
