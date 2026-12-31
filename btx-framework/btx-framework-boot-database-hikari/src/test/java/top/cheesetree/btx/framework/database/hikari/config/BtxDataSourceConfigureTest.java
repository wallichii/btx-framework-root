package top.cheesetree.btx.framework.database.hikari.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for {@link BtxDataSourceConfigure}.
 */
class BtxDataSourceConfigureTest {

    @Test
    void defaultsAreNull() {
        BtxDataSourceConfigure cfg = new BtxDataSourceConfigure();
        assertNull(cfg.getAppId());
        assertNull(cfg.getSecretKey());
    }

    @Test
    void settersAndGetters() {
        BtxDataSourceConfigure cfg = new BtxDataSourceConfigure();
        cfg.setAppId("app");
        cfg.setSecretKey("secret");
        assertEquals("app", cfg.getAppId());
        assertEquals("secret", cfg.getSecretKey());
    }
}