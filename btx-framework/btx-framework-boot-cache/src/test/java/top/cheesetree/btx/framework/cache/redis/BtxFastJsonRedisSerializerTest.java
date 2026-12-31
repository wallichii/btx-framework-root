package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxFastJsonRedisSerializer}.
 */
class BtxFastJsonRedisSerializerTest {

    @Test
    void serializeNull_returnsEmptyByteArray() {
        BtxFastJsonRedisSerializer<Object> serializer = new BtxFastJsonRedisSerializer<>();
        byte[] out = serializer.serialize(null);
        assertNotNull(out);
        assertEquals(0, out.length);
    }

    @Test
    void deserializeNullOrEmpty_returnsNull() {
        BtxFastJsonRedisSerializer<Object> serializer = new BtxFastJsonRedisSerializer<>();
        assertNull(serializer.deserialize(null));
        assertNull(serializer.deserialize(new byte[0]));
    }

    @Test
    void roundTripMap_asObject() {
        BtxFastJsonRedisSerializer<Object> serializer = new BtxFastJsonRedisSerializer<>();
        Map<String, Object> source = new HashMap<>();
        source.put("name", "btx");
        source.put("enabled", Boolean.TRUE);

        byte[] bytes = serializer.serialize(source);
        Object back = serializer.deserialize(bytes);

        assertInstanceOf(Map.class, back);
        Map<?, ?> map = (Map<?, ?>) back;
        assertEquals("btx", map.get("name"));
        assertEquals(Boolean.TRUE, map.get("enabled"));
    }

    @Test
    void roundTripTypedString() {
        BtxFastJsonRedisSerializer<String> serializer = new BtxFastJsonRedisSerializer<>(String.class);
        byte[] bytes = serializer.serialize("hello");
        assertEquals("hello", serializer.deserialize(bytes));
    }

    @Test
    void getTargetType_returnsActualType() {
        assertEquals(Object.class, new BtxFastJsonRedisSerializer<>().getTargetType());
        assertEquals(String.class, new BtxFastJsonRedisSerializer<>(String.class).getTargetType());
    }
}