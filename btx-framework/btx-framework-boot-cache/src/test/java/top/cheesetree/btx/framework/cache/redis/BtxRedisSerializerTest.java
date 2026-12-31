package top.cheesetree.btx.framework.cache.redis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Unit tests for {@link BtxRedisSerializer} identity semantics (equals/hashCode based on tag).
 */
class BtxRedisSerializerTest {

    @Test
    void equalsAndHashCode_areDrivenBySerializerTag() {
        BtxRedisSerializer a = new BtxRedisSerializer("tag1");
        BtxRedisSerializer b = new BtxRedisSerializer("tag1");
        BtxRedisSerializer c = new BtxRedisSerializer("tag2");

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertNotEquals(null, a);
        assertNotEquals("tag1", a);
    }

    @Test
    void defaultConstructor_generatesUniqueTag() {
        assertNotEquals(new BtxRedisSerializer(), new BtxRedisSerializer());
    }

    @Test
    void getterAndSetter_forSerializerTag() {
        BtxRedisSerializer serializer = new BtxRedisSerializer("x");
        assertEquals("x", serializer.getSerializerTag());
        serializer.setSerializerTag("y");
        assertEquals("y", serializer.getSerializerTag());
    }
}