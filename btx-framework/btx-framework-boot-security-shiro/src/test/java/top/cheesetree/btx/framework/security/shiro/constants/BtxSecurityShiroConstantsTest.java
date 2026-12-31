package top.cheesetree.btx.framework.security.shiro.constants;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.security.constants.BtxSecurityConst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Unit tests for shiro constants, enums and messages.
 */
class BtxSecurityShiroConstantsTest {

    @Test
    void constValues() {
        assertEquals("realm_params", BtxSecurityShiroConst.AUTH_EXT_PARAMS_KEY);
        assertEquals("ticket", BtxSecurityShiroConst.TICKET_PARAMETER);
        assertEquals("SKIP_SHIRO_AUTH", BtxSecurityShiroConst.SKIP_SHIRO_AUTH);
        // inherited from BtxSecurityConst
        assertSame(BtxSecurityConst.AUTHORIZATION_KEY, BtxSecurityShiroConst.AUTHORIZATION_KEY);
    }

    @Test
    void cacheTypeEnum() {
        assertEquals(3, BtxSecurityShiroEnum.CACHE_TYPE.values().length);
        assertEquals(BtxSecurityShiroEnum.CACHE_TYPE.REDIS, BtxSecurityShiroEnum.CACHE_TYPE.valueOf("REDIS"));
        assertEquals(BtxSecurityShiroEnum.CACHE_TYPE.INNER, BtxSecurityShiroEnum.CACHE_TYPE.valueOf("INNER"));
    }

    @Test
    void jwtAlgorithmEnum_hasFourteenEntries() {
        assertEquals(14, BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.values().length);
        assertEquals(BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.HS256,
                BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.valueOf("HS256"));
        assertEquals(BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.Ed448,
                BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.valueOf("Ed448"));
    }

    @Test
    void messages() {
        assertEquals(21000, BtxSecurityShiroMessage.SECURIT_RUNAS_ERROR.getCode().intValue());
        assertEquals(21001, BtxSecurityShiroMessage.SECURIT_JWT_UNEXIST_ERROR.getCode().intValue());
        assertEquals("非法JWT信息", BtxSecurityShiroMessage.SECURIT_JWT_ERROR.getMessage());
    }
}