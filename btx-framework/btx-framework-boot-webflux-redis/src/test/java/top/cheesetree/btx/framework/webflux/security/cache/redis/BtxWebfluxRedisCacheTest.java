package top.cheesetree.btx.framework.webflux.security.cache.redis;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import top.cheesetree.btx.framework.cache.redis.RedisTemplateFactoryImpl;
import top.cheesetree.btx.framework.webflux.security.core.model.AuthenticationInfo;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link BtxWebfluxRedisCache} with a mocked RedisTemplateFactory.
 */
class BtxWebfluxRedisCacheTest {

    @SuppressWarnings("unchecked")
    private BtxWebfluxRedisCache cacheWith(ValueOperations<String, AuthenticationInfo> valueOps,
                                           RedisTemplate<String, AuthenticationInfo> template) {
        RedisTemplateFactoryImpl factory = mock(RedisTemplateFactoryImpl.class);
        when(factory.generateRedisTemplate(AuthenticationInfo.class)).thenReturn(template);
        when(template.opsForValue()).thenReturn(valueOps);
        return new BtxWebfluxRedisCache(factory, null);
    }

    @Test
    void get_delegatesToValueOps() {
        ValueOperations<String, AuthenticationInfo> valueOps = mock(ValueOperations.class);
        RedisTemplate<String, AuthenticationInfo> template = mock(RedisTemplate.class);
        AuthenticationInfo info = mock(AuthenticationInfo.class);
        when(valueOps.get("t1")).thenReturn(info);
        BtxWebfluxRedisCache cache = cacheWith(valueOps, template);
        assertSame(info, cache.get("t1"));
    }

    @Test
    void add_setsWithExpire() {
        ValueOperations<String, AuthenticationInfo> valueOps = mock(ValueOperations.class);
        RedisTemplate<String, AuthenticationInfo> template = mock(RedisTemplate.class);
        AuthenticationInfo info = mock(AuthenticationInfo.class);
        BtxWebfluxRedisCache cache = cacheWith(valueOps, template);
        cache.add("t1", info, 120);
        verify(valueOps).set(eq("t1"), eq(info), eq(120L), eq(TimeUnit.SECONDS));
    }

    @Test
    void containsKeyAndDel_delegateToTemplate() {
        ValueOperations<String, AuthenticationInfo> valueOps = mock(ValueOperations.class);
        RedisTemplate<String, AuthenticationInfo> template = mock(RedisTemplate.class);
        when(template.hasKey("t1")).thenReturn(Boolean.TRUE);
        when(template.hasKey("missing")).thenReturn(Boolean.FALSE);
        BtxWebfluxRedisCache cache = cacheWith(valueOps, template);
        assertTrue(cache.containsKey("t1"));
        assertFalse(cache.containsKey("missing"));
        cache.del("t1");
        verify(template).delete("t1");
    }

    @Test
    void getInstance_returnsNewCache() {
        ValueOperations<String, AuthenticationInfo> valueOps = mock(ValueOperations.class);
        RedisTemplate<String, AuthenticationInfo> template = mock(RedisTemplate.class);
        BtxWebfluxRedisCache cache = cacheWith(valueOps, template);
        assertNotNull(cache.getInstance());
        assertEquals(cache.getClass(), cache.getInstance().getClass());
    }
}