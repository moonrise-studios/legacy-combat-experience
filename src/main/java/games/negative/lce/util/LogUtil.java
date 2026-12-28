package games.negative.lce.util;

import com.github.retrooper.packetevents.protocol.particle.type.ParticleType;
import com.github.retrooper.packetevents.protocol.sound.Sound;
import games.negative.lce.CombatPlugin;
import games.negative.lce.config.LogConfig;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@UtilityClass
public class LogUtil {

    public void logIncomingSound(Sound sound) {
        if (!config().isLogIncomingSoundPackets()) return;

        log.info("Incoming sound: {}", sound.getSoundId());
    }

    public void logIncomingParticle(ParticleType<?> particle) {
        if (!config().isLogIncomingParticlePackets()) return;

        log.info("Incoming particle: {}", particle.getName());
    }

    private LogConfig config() {
        return CombatPlugin.configs().logs();
    }
}
