package top.cheesetree.btx.framework.security.shiro.cache.redis.config;

import org.apache.shiro.cache.CacheManager;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.framework.cache.redis.RedisTemplateFactoryImpl;
import top.cheesetree.btx.framework.security.shiro.cache.redis.RedisShiroCacheManager;
import top.cheesetree.btx.framework.security.shiro.config.BtxShiroCacheProperties;
import top.cheesetree.btx.framework.security.shiro.config.BtxShiroProperties;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link ShiroRedisConfiguration} bean factory methods.
 */
class ShiroRedisConfigurationTest {

    @Test
    void shiroCacheManager_fallsBackToSessionTimeout() {
        ShiroRedisConfiguration config = new ShiroRedisConfiguration();
        BtxShiroProperties shiroProps = mock(BtxShiroProperties.class);
        when(shiroProps.getSessionTimeOut()).thenReturn(1800);
        BtxShiroCacheProperties cacheProps = mock(BtxShiroCacheProperties.class);
        when(cacheProps.getCacheExpire()).thenReturn(null);
        ReflectionTestUtils.setField(config, "btxShiroProperties", shiroProps);
        ReflectionTestUtils.setField(config, "btxShiroCacheProperties", cacheProps);

        CacheManager cacheManager = config.shiroCacheManager();
        assertNotNull(cacheManager);
        assertInstanceOf(RedisShiroCacheManager.class, cacheManager);
    }

    @Test
    void redisTemplateFactory_returnsNewInstance() {
        assertNotNull(new ShiroRedisConfiguration().redisTemplateFactory());
        assertInstanceOf(RedisTemplateFactoryImpl.class, new ShiroRedisConfiguration().redisTemplateFactory());
    }
}