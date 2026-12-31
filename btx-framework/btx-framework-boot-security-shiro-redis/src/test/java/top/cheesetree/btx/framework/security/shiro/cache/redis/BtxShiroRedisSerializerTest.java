package top.cheesetree.btx.framework.security.shiro.cache.redis;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxShiroRedisSerializer}.
 */
class BtxShiroRedisSerializerTest {

    private final BtxShiroRedisSerializer serializer = new BtxShiroRedisSerializer();

    @Test
    void serializeNull_returnsEmptyBytes() {
        assertEquals(0, serializer.serialize(null).length);
    }

    @Test
    void deserializeNullOrEmpty_returnsNull() {
        assertNull(serializer.deserialize(null));
        assertNull(serializer.deserialize(new byte[0]));
    }

    @Test
    void mapRoundTrip() {
        Map<String, Object> source = new HashMap<>();
        source.put("k", "v");
        byte[] bytes = serializer.serialize(source);
        Object back = serializer.deserialize(bytes);
        assertInstanceOf(Map.class, back);
        assertEquals("v", ((Map<?, ?>) back).get("k"));
    }
}