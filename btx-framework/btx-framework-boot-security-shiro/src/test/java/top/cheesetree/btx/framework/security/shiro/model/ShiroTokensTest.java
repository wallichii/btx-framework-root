package top.cheesetree.btx.framework.security.shiro.model;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.security.shiro.subject.StatelessToken;
import top.cheesetree.btx.framework.security.shiro.support.cas.CasToken;
import top.cheesetree.btx.framework.security.shiro.support.jwt.JwtToken;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for shiro auth tokens / models.
 */
class ShiroTokensTest {

    @Test
    void jwtToken_carriesJwtAndUsernamePassword() {
        JwtToken byJwt = new JwtToken("myjwt");
        assertEquals("myjwt", byJwt.getJwt());

        JwtToken byUser = new JwtToken("alice", "pwd");
        assertEquals("alice", byUser.getPrincipal());
        assertNotNull(byUser.getCredentials());
        byJwt.setJwt("changed");
        assertEquals("changed", byJwt.getJwt());
    }

    @Test
    void statelessToken_defaultAndExplicit() {
        assertNotNull(new StatelessToken().getToken()); // default UUID present
        assertEquals("tok", new StatelessToken("tok").getToken());
        StatelessToken user = new StatelessToken("bob", "secret");
        assertEquals("bob", user.getPrincipal());
    }

    @Test
    void casToken_principalAndCredentials() {
        CasToken token = new CasToken("ST-123", "user42");
        assertEquals("user42", token.getPrincipal());
        assertEquals("ST-123", token.getCredentials());
        assertFalse(token.isRememberMe());
        token.setRememberMe(true);
        assertEquals(true, token.isRememberMe());
    }

    @Test
    void authTokenInfo_accessors() {
        AuthTokenInfo info = new AuthTokenInfo();
        info.setAccessToken("a");
        info.setRefreshToken("r");
        assertEquals("a", info.getAccessToken());
        assertEquals("r", info.getRefreshToken());
    }
}