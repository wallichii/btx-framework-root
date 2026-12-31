package top.cheesetree.btx.framework.webflux.security.core;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.core.exception.BtxException;
import top.cheesetree.btx.framework.security.constants.BtxSecurityConst;
import top.cheesetree.btx.framework.webflux.exception.UnauthorizedException;
import top.cheesetree.btx.framework.webflux.security.core.comm.AuthenticationException;
import top.cheesetree.btx.framework.webflux.security.core.comm.BtxWebfluxSecurityConst;
import top.cheesetree.btx.framework.webflux.security.core.config.BtxWebfluxSecurityProperties;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for webflux security constants, exceptions and properties.
 */
class WebfluxSecurityCommonTest {

    @Test
    void constValues() {
        assertEquals("TOKEN:", BtxWebfluxSecurityConst.CACHE_KEY_PREFIX_TOKEN);
        assertSame(BtxSecurityConst.AUTHORIZATION_KEY, BtxWebfluxSecurityConst.AUTHORIZATION_KEY);
    }

    @Test
    void authenticationException_carriesMessageAndCode() {
        AuthenticationException e = new AuthenticationException("bad", "A001");
        assertEquals("bad", e.getMessage());
        assertEquals("A001", e.getErrcode());
        assertInstanceOf(BtxException.class, e);
    }

    @Test
    void unauthorizedException_isBtxException() {
        assertInstanceOf(BtxException.class, new UnauthorizedException());
    }

    @Test
    void securityPropertiesDefaults() {
        BtxWebfluxSecurityProperties p = new BtxWebfluxSecurityProperties();
        assertEquals("Authorization", p.getTokenKey());
        assertFalse(p.isAutoPermission());
        assertEquals(3600, p.getTimeOut());
        assertTrue(p.isEnabled());
        assertNull(p.getAuthType());
    }
}