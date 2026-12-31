package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxKeyStringRedisSerializer}.
 */
class BtxKeyStringRedisSerializerTest {

    @Test
    void serialize_prependsPrefix() {
        BtxKeyStringRedisSerializer serializer = new BtxKeyStringRedisSerializer("pre:");
        assertArrayEquals("pre:abc".getBytes(StandardCharsets.UTF_8), serializer.serialize("abc"));
    }

    @Test
    void deserialize_stripsPrefix() {
        BtxKeyStringRedisSerializer serializer = new BtxKeyStringRedisSerializer("pre:");
        assertEquals("abc", serializer.deserialize("pre:abc".getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void roundTrip_restoresOriginalKey() {
        BtxKeyStringRedisSerializer serializer = new BtxKeyStringRedisSerializer("ns_");
        assertEquals("user-1", serializer.deserialize(serializer.serialize("user-1")));
    }

    @Test
    void nullInput_returnsNull() {
        BtxKeyStringRedisSerializer serializer = new BtxKeyStringRedisSerializer("pre:");
        assertNull(serializer.serialize(null));
        assertNull(serializer.deserialize(null));
    }

    @Test
    void prefixContainingRegexMetachars_roundTripsLiterally() {
        // 旧实现用 replaceFirst(prefix,"") 把前缀当正则，遇到含 + . * 等元字符的前缀会失败。
        BtxKeyStringRedisSerializer serializer = new BtxKeyStringRedisSerializer("a+b");
        assertEquals("a+bz", new String(serializer.serialize("z"), java.nio.charset.StandardCharsets.UTF_8));
        assertEquals("z", serializer.deserialize(serializer.serialize("z")));
    }
}