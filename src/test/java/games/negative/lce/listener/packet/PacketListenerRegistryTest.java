package games.negative.lce.listener.packet;

import gg.moonrise.moss.spring.SpringComponent;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PacketListenerRegistryTest {

    /** Spring reads the interfaces of a bean as class files, and Paper hides those of another plugin: startup fails. */
    @Test
    void noBeanImplementsAnInterfaceOfAnotherPlugin() throws ClassNotFoundException {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(SpringComponent.class));
        List<String> beans = scanner.findCandidateComponents("games.negative.lce").stream()
                .map(bean -> bean.getBeanClassName()).toList();

        assertFalse(beans.isEmpty());
        for (String bean : beans) {
            Class<?> type = Class.forName(bean, false, getClass().getClassLoader());
            List<String> foreign = Arrays.stream(type.getInterfaces()).map(Class::getName)
                    .filter(name -> name.startsWith("com.github.retrooper.") || name.startsWith("com.sk89q.")
                            || name.startsWith("me.clip."))
                    .toList();
            assertEquals(List.of(), foreign, bean);
        }
    }
}
