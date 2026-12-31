package top.cheesetree.btx.framework.core.constants;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxConsts} constant values.
 */
class BtxConstsTest {

    @Test
    void emptyAndBlankStrings() {
        assertEquals("", BtxConsts.EMPTY);
        assertEquals(" ", BtxConsts.BLANK);
    }

    @Test
    void defaultEncoding_isUtf8() {
        assertSame(StandardCharsets.UTF_8, BtxConsts.DEF_ENCODE);
    }

    @Test
    void emptyArray_isEmpty() {
        assertTrue(Arrays.equals(new String[0], BtxConsts.EMPTY_ARRAY));
        assertEquals(0, BtxConsts.EMPTY_ARRAY.length);
    }
}