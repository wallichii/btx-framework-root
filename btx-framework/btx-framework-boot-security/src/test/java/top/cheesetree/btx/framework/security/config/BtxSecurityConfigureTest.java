package top.cheesetree.btx.framework.security.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Verifies {@link BtxSecurityConfigure} enables its configuration-properties bean.
 */
class BtxSecurityConfigureTest {

    @Test
    void registersBtxSecurityPropertiesBean() {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(BtxSecurityConfigure.class)) {
            assertNotNull(ctx.getBean(BtxSecurityProperties.class));
        }
    }
}