package top.cheesetree.btx.project.nacos.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link NacosConfigure} annotation wiring.
 */
class NacosConfigureTest {

    @Test
    void instantiable() {
        assertNotNull(new NacosConfigure());
    }

    @Test
    void carriesSpringConfigurationAnnotations() {
        assertNotNull(NacosConfigure.class.getAnnotation(Configuration.class));
        assertNotNull(NacosConfigure.class.getAnnotation(ConditionalOnProperty.class));
    }
}