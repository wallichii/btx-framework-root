package top.cheesetree.btx.framework.webflux.security.cache.redis.config;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.framework.cache.redis.RedisTemplateFactoryImpl;
import top.cheesetree.btx.framework.webflux.security.cache.redis.BtxWebfluxRedisCache;
import top.cheesetree.btx.framework.webflux.security.core.config.BtxWebfluxCacheProperties;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

/**
 * Unit test for {@link BtxWebfluxRedisConfiguration}.
 */
class BtxWebfluxRedisConfigurationTest {

    @Test
    void btxWebfluxRedisCache_bean() {
        BtxWebfluxRedisConfiguration config = new BtxWebfluxRedisConfiguration();
        ReflectionTestUtils.setField(config, "redisTemplateFactory", mock(RedisTemplateFactoryImpl.class));
        ReflectionTestUtils.setField(config, "btxWebfluxCacheProperties", mock(BtxWebfluxCacheProperties.class));

        BtxWebfluxRedisCache cache = config.btxWebfluxRedisCache();
        assertNotNull(cache);
    }
}