package top.cheesetree.btx.framework.webflux.security.core.cache.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.framework.webflux.security.core.config.BtxWebfluxCacheProperties;
import top.cheesetree.btx.framework.webflux.security.core.model.AuthenticationInfo;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link BtxWebfluxCaffeineConfigure} bean factory methods.
 */
class BtxWebfluxCaffeineConfigureTest {

    @Test
    void caffeineCacheBean_created() {
        BtxWebfluxCaffeineConfigure config = new BtxWebfluxCaffeineConfigure();
        ReflectionTestUtils.setField(config, "btxWebfluxCacheProperties", new BtxWebfluxCacheProperties());
        Cache<String, AuthenticationInfo> cache = config.caffeineCache();
        assertNotNull(cache);
    }

    @Test
    void btxWebfluxCaffeineCacheBean_created() {
        BtxWebfluxCaffeineConfigure config = new BtxWebfluxCaffeineConfigure();
        ReflectionTestUtils.setField(config, "btxWebfluxCacheProperties", new BtxWebfluxCacheProperties());
        Cache<String, AuthenticationInfo> cache = config.caffeineCache();
        ReflectionTestUtils.setField(config, "caffeineCache", cache);
        assertNotNull(config.btxWebfluxCaffeineCache());
    }
}