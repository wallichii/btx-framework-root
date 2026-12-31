package top.cheesetree.btx.framework.webflux.security.core.model;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.webflux.model.dto.FileInfoDTO;
import top.cheesetree.btx.framework.webflux.security.model.WebfluxAuthTokenInfo;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for webflux security core models.
 */
class WebfluxModelsTest {

    @Test
    void statelessToken() {
        StatelessToken token = new StatelessToken("alice", "secret");
        assertSame("alice", token.getPrincipal());
        assertSame("secret", token.getCredentials());
        // setter only on `authenticated` (no getter exposed by the class/interface)
        token.setAuthenticated(true);
    }

    @Test
    void simpleAuthorizationInfo() {
        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo("cred", "principal", true);
        assertSame("principal", info.getPrincipals());
        assertSame("cred", info.getCredentials());
        assertTrue(info.isAuthenticated());
    }

    @Test
    void webfluxAuthTokenInfo() {
        WebfluxAuthTokenInfo info = new WebfluxAuthTokenInfo();
        info.setAccessToken("a");
        info.setRefreshToken("r");
        info.setExpires_in(3600);
        assertEquals("a", info.getAccessToken());
        assertEquals("r", info.getRefreshToken());
        assertEquals(3600, info.getExpires_in());
    }

    @Test
    void fileInfoDto() {
        FileInfoDTO f = new FileInfoDTO();
        f.setFilename("x");
        f.setFilekey("k");
        f.setFiledata("data".getBytes());
        assertEquals("x", f.getFilename());
        assertEquals("k", f.getFilekey());
        assertEquals("data", new String(f.getFiledata()));
    }
}