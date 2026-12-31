package top.cheesetree.btx.framework.core.json;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.core.constants.BtxMessage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link CommJSON}.
 */
class CommJSONTest {

    @Test
    void defaultConstructor_isSystemError() {
        CommJSON<Object> json = new CommJSON<>();
        assertEquals(BtxMessage.SYSTEM_ERROR.getCode(), json.getRet());
        assertEquals("系统错误", json.getMsg());
        assertEquals("", json.getSubcode());
        assertNull(json.getResult());
        assertFalse(json.checkSuc());
    }

    @Test
    void resultConstructor_isSuccessWithPayload() {
        CommJSON<String> json = new CommJSON<>("payload");
        assertEquals(BtxMessage.SUCCESS.getCode(), json.getRet());
        assertEquals("payload", json.getResult());
        assertTrue(json.checkSuc());
    }

    @Test
    void btxMessageConstructor_mapsCodeAndMsg() {
        CommJSON<Object> json = new CommJSON<>(BtxMessage.BUSI_ERROR);
        assertEquals(1, json.getRet().intValue());
        assertEquals("业务错误", json.getMsg());
        assertFalse(json.checkSuc());
    }

    @Test
    void retMsgConstructor() {
        CommJSON<Object> json = new CommJSON<>(2, "err");
        assertEquals(2, json.getRet().intValue());
        assertEquals("err", json.getMsg());
        assertEquals("", json.getSubcode());
        assertNull(json.getResult());
    }

    @Test
    void checkSuc_isTrueOnlyWhenRetEqualsZero() {
        CommJSON<Object> json = new CommJSON<>(2, "err");
        assertFalse(json.checkSuc());
        json.setRet(0);
        assertTrue(json.checkSuc());
    }
}