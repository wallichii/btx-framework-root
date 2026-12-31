package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for {@link RedisTemplateFactoryImpl}.
 */
class RedisTemplateFactoryImplTest {

    private RedisTemplateFactoryImpl newFactory() {
        RedisTemplateFactoryImpl factory = new RedisTemplateFactoryImpl();
        ReflectionTestUtils.setField(factory, "redisConnectionFactory", mock(RedisConnectionFactory.class));
        BtxRedisCacheProperties props = new BtxRedisCacheProperties();
        props.setUseKeyPrefix(false);
        ReflectionTestUtils.setField(factory, "btxRedisCacheProperties", props);
        return factory;
    }

    @Test
    void generateRedisTemplate_buildsAndCachesSameInstance() {
        RedisTemplateFactoryImpl factory = newFactory();
        RedisTemplate<String, Object> template = factory.generateRedisTemplate(Object.class);
        assertNotNull(template);
        assertSame(template, factory.generateRedisTemplate(Object.class));
    }

    @Test
    void generateRedisTemplate_stringValueUsesStringSerializer() {
        RedisTemplateFactoryImpl factory = newFactory();
        RedisTemplate<String, String> template = factory.generateRedisTemplate(String.class, String.class);
        assertNotNull(template);
        assertNotNull(template.getValueSerializer());
    }

    @Test
    void keyValueMapKey_equalsByComponents() {
        BtxRedisSerializer s1 = new BtxRedisSerializer("t");
        BtxRedisSerializer s2 = new BtxRedisSerializer("t");
        RedisTemplateFactoryImpl.KeyValueMapKey k1 =
                new RedisTemplateFactoryImpl.KeyValueMapKey(String.class, Integer.class, true, s1);
        RedisTemplateFactoryImpl.KeyValueMapKey k2 =
                new RedisTemplateFactoryImpl.KeyValueMapKey(String.class, Integer.class, true, s2);
        RedisTemplateFactoryImpl.KeyValueMapKey k3 =
                new RedisTemplateFactoryImpl.KeyValueMapKey(String.class, Integer.class, false, s1);

        assertEquals(k1, k1);
        assertEquals(k1, k2);
        assertEquals(k1.hashCode(), k2.hashCode());
        assertNotEquals(k1, k3);
        assertNotEquals(k1, null);
    }

    @Test
    void keyValueMapKey_supportsNullSerializer() {
        RedisTemplateFactoryImpl.KeyValueMapKey a =
                new RedisTemplateFactoryImpl.KeyValueMapKey(String.class, Long.class, false, null);
        RedisTemplateFactoryImpl.KeyValueMapKey b =
                new RedisTemplateFactoryImpl.KeyValueMapKey(String.class, Long.class, false, null);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNull(a.getBtxRedisSerializer());
    }
}