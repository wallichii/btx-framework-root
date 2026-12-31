package top.cheesetree.btx.framework.security.shiro.config;

import org.apereo.cas.client.Protocol;
import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.security.constants.BtxSecurityEnum;
import top.cheesetree.btx.framework.security.shiro.constants.BtxSecurityShiroEnum;
import top.cheesetree.btx.framework.security.shiro.support.cas.BtxShiroCasProperties;
import top.cheesetree.btx.framework.security.shiro.support.jwt.BtxShiroJwtProperties;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for shiro configuration properties defaults.
 */
class BtxShiroPropertiesTest {

    @Test
    void shiroPropertiesDefaults() {
        BtxShiroProperties p = new BtxShiroProperties();
        assertEquals(1800, p.getSessionTimeOut());
        assertSame(BtxSecurityEnum.AuthType.SESSION, p.getAuthType());
        assertEquals("Authorization", p.getTokenKey());
        assertFalse(p.isAutoPermission());
        assertFalse(p.isIgnoreToken());
        assertNull(p.getCookieName());
        p.setAuthType(BtxSecurityEnum.AuthType.JWT);
        assertSame(BtxSecurityEnum.AuthType.JWT, p.getAuthType());
    }

    @Test
    void corsPropertiesDefaults() {
        BtxShiroCorsProperties p = new BtxShiroCorsProperties();
        assertFalse(p.getEnabled());
        assertTrue(p.getOrigins().isEmpty());
        assertEquals(0, p.getAllowHeaders().length);
        assertEquals(0, p.getMethods().length);
        assertEquals(0, p.getExposedHeaders().length);
        assertEquals("true", p.getAllowCredentials());
        assertEquals(-1, p.getMaxAge());
    }

    @Test
    void csrfPropertiesDefaults() {
        BtxShiroCsrfProperties p = new BtxShiroCsrfProperties();
        assertFalse(p.getEnabled());
        assertTrue(p.getDomains().isEmpty());
    }

    @Test
    void jwtPropertiesDefaults() {
        BtxShiroJwtProperties p = new BtxShiroJwtProperties();
        assertEquals("sub", p.getSubKey());
        assertSame(BtxSecurityShiroEnum.JWT_ALGORITHM_TYPE.HS256, p.getAlgorithmName());
        assertNull(p.getSecretKey());
    }

    @Test
    void casPropertiesDefaults() {
        BtxShiroCasProperties p = new BtxShiroCasProperties();
        assertSame(Protocol.CAS3, p.getValidationType());
        assertFalse(p.getSkipTicketValidation());
    }

    @Test
    void cachePropertiesDefaults() {
        BtxShiroCacheProperties p = new BtxShiroCacheProperties();
        assertFalse(p.isEnabled());
        assertSame(BtxSecurityShiroEnum.CACHE_TYPE.INNER, p.getCacheType());
        assertEquals("authenticationCache", p.getAuthenticationCacheName());
        assertEquals("authorizationCache", p.getAuthorizationCacheName());
    }
}