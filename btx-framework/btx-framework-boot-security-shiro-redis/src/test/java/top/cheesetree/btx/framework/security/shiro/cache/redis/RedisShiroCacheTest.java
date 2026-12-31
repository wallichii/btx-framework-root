package top.cheesetree.btx.framework.security.shiro.cache.redis;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link RedisShiroCache} using a mocked RedisTemplate.
 */
class RedisShiroCacheTest {

    @SuppressWarnings("unchecked")
    private RedisShiroCache<String, String> newCache(RedisTemplate<String, String> template) {
        return new RedisShiroCache<>(template, "pfx", 100);
    }

    @Test
    void get_readsPrefixedKey() {
        RedisTemplate<String, String> template = mock(RedisTemplate.class);
        ValueOperations<String, String> valueOps = mock(ValueOperations.class);
        when(template.opsForValue()).thenReturn(valueOps);
        when(valueOps.get("pfx:k1")).thenReturn("v1");

        RedisShiroCache<String, String> cache = newCache(template);
        assertEquals("v1", cache.get("k1"));
        verify(valueOps).get("pfx:k1");
    }

    @Test
    void put_writesWithExpireAndReturnsNull() {
        RedisTemplate<String, String> template = mock(RedisTemplate.class);
        ValueOperations<String, String> valueOps = mock(ValueOperations.class);
        when(template.opsForValue()).thenReturn(valueOps);

        RedisShiroCache<String, String> cache = newCache(template);
        assertNull(cache.put("k1", "v1"));
        verify(valueOps).set(eq("pfx:k1"), eq("v1"), eq(100L), eq(TimeUnit.SECONDS));
    }
}