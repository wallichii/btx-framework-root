package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.cache.RedisCacheConfiguration;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the static factory
 * {@link BtxRedisCacheManager#createRedisCacheConfiguration(BtxRedisConfigProperties)}.
 */
class BtxRedisCacheManagerTest {

    @Test
    void appliesCustomPrefixAndDisallowsNullCaching() {
        BtxRedisConfigProperties props = new BtxRedisConfigProperties();
        props.setTimeToLive(Duration.ofSeconds(30));
        props.setUseKeyPrefix(true);
        props.setKeyPrefix("btx");
        props.setCacheNullValues(false);

        RedisCacheConfiguration cfg = BtxRedisCacheManager.createRedisCacheConfiguration(props);
        assertNotNull(cfg);
        // computePrefixWith(name -> keyPrefix + name + ":")   →   "btx" + "users" + ":"
        assertEquals("btxusers:", cfg.getKeyPrefixFor("users"));
        assertTrue(cfg.usePrefix());
        assertFalse(cfg.getAllowCacheNullValues());
    }

    @Test
    void blankKeyPrefixKeepsSimplePrefix() {
        BtxRedisConfigProperties props = new BtxRedisConfigProperties();
        props.setUseKeyPrefix(true);
        props.setKeyPrefix("");

        RedisCacheConfiguration cfg = BtxRedisCacheManager.createRedisCacheConfiguration(props);
        // default simple prefix path (cacheName + ":"), Spring Data Redis 4.x renders as "users::"
        assertEquals("users::", cfg.getKeyPrefixFor("users"));
        assertTrue(cfg.getAllowCacheNullValues());
    }

    @Test
    void useKeyPrefixFalseKeepsSimplePrefixAndAllowsNull() {
        BtxRedisConfigProperties props = new BtxRedisConfigProperties();
        props.setUseKeyPrefix(false);
        props.setKeyPrefix("ignored");

        RedisCacheConfiguration cfg = BtxRedisCacheManager.createRedisCacheConfiguration(props);
        assertEquals("users::", cfg.getKeyPrefixFor("users"));
        assertTrue(cfg.getAllowCacheNullValues());
    }
}