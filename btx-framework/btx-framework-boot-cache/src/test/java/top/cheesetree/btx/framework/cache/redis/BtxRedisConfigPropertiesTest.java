package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link BtxRedisConfigProperties#setDefaultValues}.
 */
class BtxRedisConfigPropertiesTest {

    @Test
    void setDefaultValues_onlyFillsNullFields() {
        BtxRedisConfigProperties child = new BtxRedisConfigProperties();
        child.setTimeToLive(Duration.ofSeconds(5)); // already set -> should be kept

        BtxRedisConfigProperties def = new BtxRedisConfigProperties();
        def.setTimeToLive(Duration.ofSeconds(100));
        def.setKeyPrefix("p");
        def.setCacheNullValues(Boolean.TRUE);
        def.setEvictAllowPattern(Boolean.FALSE);

        child.setDefaultValues(def);

        assertEquals(Duration.ofSeconds(5), child.getTimeToLive());
        assertEquals("p", child.getKeyPrefix());
        assertEquals(Boolean.TRUE, child.getCacheNullValues());
        assertEquals(Boolean.FALSE, child.getEvictAllowPattern());
    }

    @Test
    void defaultUseKeyPrefix_isTrue() {
        assertEquals(Boolean.TRUE, new BtxRedisConfigProperties().getUseKeyPrefix());
    }

    @Test
    void cachesMapIsMutable() {
        BtxRedisCacheProperties props = new BtxRedisCacheProperties();
        BtxRedisConfigProperties perCache = new BtxRedisConfigProperties();
        props.getCaches().put("user", perCache);
        assertEquals(perCache, props.getCaches().get("user"));
    }
}