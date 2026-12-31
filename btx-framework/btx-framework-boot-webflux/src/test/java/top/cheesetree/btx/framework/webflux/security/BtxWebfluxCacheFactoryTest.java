package top.cheesetree.btx.framework.webflux.security;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.framework.webflux.security.core.cache.IBtxWebfluxCache;
import top.cheesetree.btx.framework.webflux.security.core.cache.caffeine.BtxWebfluxCaffeineCache;
import top.cheesetree.btx.framework.webflux.security.core.model.AuthenticationInfo;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxWebfluxCacheFactory}.
 */
class BtxWebfluxCacheFactoryTest {

    @Test
    void generateCache_cachesByTypeKey() {
        BtxWebfluxCacheFactory factory = new BtxWebfluxCacheFactory();
        ReflectionTestUtils.setField(factory, "btxWebfluxCache",
                new BtxWebfluxCaffeineCache<>(Caffeine.newBuilder().build()));

        IBtxWebfluxCache<String, AuthenticationInfo> c1 = factory.generateCache();
        IBtxWebfluxCache<String, AuthenticationInfo> c2 = factory.generateCache();
        assertNotNull(c1);
        assertSame(c1, c2);
    }

    @Test
    void keyValueMapKey_equality() {
        BtxWebfluxCacheFactory.KeyValueMapKey a =
                new BtxWebfluxCacheFactory.KeyValueMapKey(String.class, Integer.class);
        BtxWebfluxCacheFactory.KeyValueMapKey b =
                new BtxWebfluxCacheFactory.KeyValueMapKey(String.class, Integer.class);
        BtxWebfluxCacheFactory.KeyValueMapKey c =
                new BtxWebfluxCacheFactory.KeyValueMapKey(String.class, Long.class);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}