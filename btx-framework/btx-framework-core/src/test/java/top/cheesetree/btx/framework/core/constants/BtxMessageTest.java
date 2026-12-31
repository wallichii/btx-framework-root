package top.cheesetree.btx.framework.core.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxMessage}.
 */
class BtxMessageTest {

    @Test
    void predefinedConstants_haveExpectedCodeAndMessage() {
        assertEquals(0, BtxMessage.SUCCESS.getCode().intValue());
        assertEquals("", BtxMessage.SUCCESS.getMessage());

        assertEquals(-1, BtxMessage.SYSTEM_ERROR.getCode().intValue());
        assertEquals("系统错误", BtxMessage.SYSTEM_ERROR.getMessage());

        assertEquals(-1, BtxMessage.UNKOWN_ERROR.getCode().intValue());
        assertEquals("未知错误", BtxMessage.UNKOWN_ERROR.getMessage());

        assertEquals(1, BtxMessage.BUSI_ERROR.getCode().intValue());
        assertEquals("业务错误", BtxMessage.BUSI_ERROR.getMessage());

        assertEquals(1, BtxMessage.VALIDATE_ERROR.getCode().intValue());
        assertEquals("校验不通过", BtxMessage.VALIDATE_ERROR.getMessage());

        assertEquals(-1, BtxMessage.EXCEPTION_ERROR_ERROR.getCode().intValue());
    }

    @Test
    void constructorAndGetters() {
        BtxMessage message = new BtxMessage(7, "hi");
        assertEquals(7, message.getCode().intValue());
        assertEquals("hi", message.getMessage());
    }

    @Test
    void settersUpdateState() {
        BtxMessage message = new BtxMessage();
        assertNull(message.getCode());
        assertNull(message.getMessage());
        message.setCode(9);
        message.setMessage("z");
        assertEquals(9, message.getCode().intValue());
        assertEquals("z", message.getMessage());
    }

    @Test
    void lombokDataEqualityAndHashCode() {
        BtxMessage a = new BtxMessage(1, "x");
        BtxMessage b = new BtxMessage(1, "x");
        BtxMessage c = new BtxMessage(1, "y");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}