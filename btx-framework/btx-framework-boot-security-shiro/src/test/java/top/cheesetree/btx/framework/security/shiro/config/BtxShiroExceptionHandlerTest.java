package top.cheesetree.btx.framework.security.shiro.config;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.authz.UnauthenticatedException;
import org.apache.shiro.authz.UnauthorizedException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import top.cheesetree.btx.framework.core.json.CommJSON;
import top.cheesetree.btx.framework.security.constants.BtxSecurityMessage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link BtxShiroExceptionHandler}.
 */
class BtxShiroExceptionHandlerTest {

    private final BtxShiroExceptionHandler handler = new BtxShiroExceptionHandler();

    @Test
    void authorizeError_plainMessage_usesUnauthCode403() {
        ResponseEntity<CommJSON> resp = handler.authrizeErrorHandler(new UnauthorizedException("denied"));
        assertEquals(HttpStatus.FORBIDDEN, resp.getStatusCode());
        assertNotNull(resp.getBody());
        assertEquals(BtxSecurityMessage.SECURIT_UNAUTH_ERROR.getCode(), resp.getBody().getRet());
        assertEquals("denied", resp.getBody().getMsg());
    }

    @Test
    void authorizeError_jsonMessage_parsedIntoBody() {
        ResponseEntity<CommJSON> resp =
                handler.authrizeErrorHandler(new AuthorizationException("{\"ret\":9,\"msg\":\"custom\"}"));
        assertEquals(HttpStatus.FORBIDDEN, resp.getStatusCode());
        assertEquals(9, resp.getBody().getRet().intValue());
        assertEquals("custom", resp.getBody().getMsg());
    }

    @Test
    void authenticateError_plainMessage_usesUnloginCode401() {
        ResponseEntity<CommJSON> resp = handler.authenterrorHandler(new UnauthenticatedException("no login"));
        assertEquals(HttpStatus.UNAUTHORIZED, resp.getStatusCode());
        assertEquals(BtxSecurityMessage.SECURIT_UNLOGIN_ERROR.getCode(), resp.getBody().getRet());
        assertEquals("no login", resp.getBody().getMsg());
    }

    @Test
    void authenticateError_jsonMessage_parsedIntoBody() {
        ResponseEntity<CommJSON> resp =
                handler.authenterrorHandler(new AuthenticationException("{\"ret\":8}"));
        assertEquals(HttpStatus.UNAUTHORIZED, resp.getStatusCode());
        assertEquals(8, resp.getBody().getRet().intValue());
    }
}