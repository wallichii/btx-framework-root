package top.cheesetree.btx.framework.security.constants;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.core.constants.BtxConsts;
import top.cheesetree.btx.framework.core.constants.BtxMessage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for security constants, messages and enums.
 */
class BtxSecurityConstantsTest {

    @Test
    void constValues() {
        assertEquals("Authorization", BtxSecurityConst.AUTHORIZATION_KEY);
        assertEquals("BtxCookie", BtxSecurityConst.COOIKE_NAME);
        // inherits BtxConsts members
        assertSame(BtxConsts.DEF_ENCODE, top.cheesetree.btx.framework.security.constants.BtxSecurityConst.DEF_ENCODE);
    }

    @Test
    void messages_extendBtxMessage() {
        assertEquals(20001, BtxSecurityMessage.SECURIT_LOGIN_ERROR.getCode().intValue());
        assertEquals("登录失败", BtxSecurityMessage.SECURIT_LOGIN_ERROR.getMessage());
        assertEquals(20002, BtxSecurityMessage.SECURIT_UNLOGIN_ERROR.getCode().intValue());
        assertEquals(20003, BtxSecurityMessage.SECURIT_UNAUTH_ERROR.getCode().intValue());
        assertEquals(20004, BtxSecurityMessage.SECURIT_CAS_TICKET_ERROR.getCode().intValue());
        assertEquals(20005, BtxSecurityMessage.SECURIT_CSRF_ERROR.getCode().intValue());
        assertInstanceOf(BtxMessage.class, BtxSecurityMessage.SECURIT_LOGIN_ERROR);
    }

    @Test
    void authTypeEnum() {
        assertArrayEquals(
                new BtxSecurityEnum.AuthType[]{
                        BtxSecurityEnum.AuthType.SESSION,
                        BtxSecurityEnum.AuthType.TOKEN,
                        BtxSecurityEnum.AuthType.JWT,
                        BtxSecurityEnum.AuthType.CAS,
                        BtxSecurityEnum.AuthType.EXT_TOKEN},
                BtxSecurityEnum.AuthType.values());
        assertEquals(BtxSecurityEnum.AuthType.JWT, BtxSecurityEnum.AuthType.valueOf("JWT"));
    }

    @Test
    void cacheTypeEnum() {
        assertEquals(2, BtxSecurityEnum.CacheType.values().length);
        assertEquals(BtxSecurityEnum.CacheType.REDIS, BtxSecurityEnum.CacheType.valueOf("REDIS"));
    }

    private static void assertInstanceOf(Class<?> type, Object obj) {
        org.junit.jupiter.api.Assertions.assertInstanceOf(type, obj);
    }
}