package top.cheesetree.btx.framework.web.session.config;

import org.junit.jupiter.api.Test;
import org.springframework.session.SaveMode;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for session configuration classes.
 */
class BtxSessionConfigTest {

    @Test
    void properties_haveDocumentedDefaults() {
        BtxSessionConfigProperties props = new BtxSessionConfigProperties();
        assertEquals("spring:session", props.getNamespace());
        assertEquals(Duration.parse("PT30M"), props.getTimeout());
        assertEquals(SaveMode.ON_SET_ATTRIBUTE, props.getSaveMode());
    }

    @Test
    void redisSessionConfig_constructsWithoutError() {
        BtxRedisSessionConfig config = new BtxRedisSessionConfig();
        assertNotNull(config);
    }
}