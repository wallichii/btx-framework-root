package top.cheesetree.btx.framework.security.shiro.cache.redis;

import org.apache.shiro.cache.Cache;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.RedisTemplate;
import top.cheesetree.btx.framework.cache.redis.RedisTemplateFactoryImpl;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit test for {@link RedisShiroCacheManager}.
 */
class RedisShiroCacheManagerTest {

    @Test
    @SuppressWarnings("unchecked")
    void getCache_returnsRedisShiroCache() {
        RedisTemplateFactoryImpl factory = mock(RedisTemplateFactoryImpl.class);
        when(factory.generateRedisTemplate(any(Class.class), any(Class.class), any()))
                .thenReturn(mock(RedisTemplate.class));

        RedisShiroCacheManager manager = new RedisShiroCacheManager(factory, 60);
        Cache<Object, Object> cache = manager.getCache("realm-cache");

        assertNotNull(cache);
        assertInstanceOf(RedisShiroCache.class, cache);
    }
}