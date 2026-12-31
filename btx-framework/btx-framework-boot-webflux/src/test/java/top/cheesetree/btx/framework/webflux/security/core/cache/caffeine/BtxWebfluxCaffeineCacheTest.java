package top.cheesetree.btx.framework.webflux.security.core.cache.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.webflux.security.core.cache.IBtxWebfluxCache;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxWebfluxCaffeineCache} backed by a real Caffeine cache.
 */
class BtxWebfluxCaffeineCacheTest {

    @Test
    void addGetContainsDel_roundTrip() {
        Cache<String, String> caffeine = Caffeine.newBuilder().build();
        BtxWebfluxCaffeineCache<String, String> cache = new BtxWebfluxCaffeineCache<>(caffeine);

        cache.add("k1", "v1", 100);
        assertTrue(cache.containsKey("k1"));
        assertEquals("v1", cache.get("k1"));

        cache.del("k1");
        assertFalse(cache.containsKey("k1"));
        assertNull(cache.get("k1"));
    }

    @Test
    void getInstance_returnsNewInstanceSharingCache() {
        Cache<String, String> caffeine = Caffeine.newBuilder().build();
        BtxWebfluxCaffeineCache<String, String> cache = new BtxWebfluxCaffeineCache<>(caffeine);
        cache.add("shared", "yes", 60);
        IBtxWebfluxCache<String, String> copy = cache.getInstance();
        assertNotNull(copy);
        assertEquals("yes", copy.get("shared"));
    }
}