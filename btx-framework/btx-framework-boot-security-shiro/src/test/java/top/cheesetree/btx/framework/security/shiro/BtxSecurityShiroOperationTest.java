package top.cheesetree.btx.framework.security.shiro;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import top.cheesetree.btx.framework.core.json.CommJSON;
import top.cheesetree.btx.framework.security.shiro.model.AuthTokenInfo;
import top.cheesetree.btx.framework.security.shiro.model.BtxShiroSecurityAuthUserDTO;
import top.cheesetree.btx.framework.security.shiro.model.BtxShiroSecurityUserDTO;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link BtxSecurityShiroOperation} with {@code SecurityUtils} statically mocked.
 */
class BtxSecurityShiroOperationTest {

    private final BtxSecurityShiroOperation<BtxShiroSecurityUserDTO, AuthTokenInfo> op =
            new BtxSecurityShiroOperation<>();

    private BtxShiroSecurityAuthUserDTO authWith(BtxShiroSecurityUserDTO user, AuthTokenInfo token) {
        BtxShiroSecurityAuthUserDTO<BtxShiroSecurityUserDTO, AuthTokenInfo> auth = new BtxShiroSecurityAuthUserDTO<>();
        auth.setUser(user);
        auth.setAuthinfo(token);
        return auth;
    }

    @Test
    void getUserInfoAndUserId_fromPrincipal() {
        BtxShiroSecurityUserDTO user = new BtxShiroSecurityUserDTO();
        user.setUid("u1");
        try (MockedStatic<SecurityUtils> ms = mockStatic(SecurityUtils.class)) {
            Subject subject = mock(Subject.class);
            ms.when(SecurityUtils::getSubject).thenReturn(subject);
            when(subject.getPrincipal()).thenReturn(authWith(user, null));

            assertSame(user, op.getUserInfo());
            assertEquals("u1", op.getUserId());
        }
    }

    @Test
    void nullPrincipal_yieldsNulls() {
        try (MockedStatic<SecurityUtils> ms = mockStatic(SecurityUtils.class)) {
            Subject subject = mock(Subject.class);
            ms.when(SecurityUtils::getSubject).thenReturn(subject);
            when(subject.getPrincipal()).thenReturn(null);

            assertNull(op.getUserInfo());
            assertNull(op.getUserId());
            assertNull(op.getAuthInfo());
        }
    }

    @Test
    void getAuthInfo_fromPrincipal() {
        AuthTokenInfo token = new AuthTokenInfo();
        token.setAccessToken("at");
        try (MockedStatic<SecurityUtils> ms = mockStatic(SecurityUtils.class)) {
            Subject subject = mock(Subject.class);
            ms.when(SecurityUtils::getSubject).thenReturn(subject);
            when(subject.getPrincipal()).thenReturn(authWith(new BtxShiroSecurityUserDTO(), token));

            assertSame(token, op.getAuthInfo());
        }
    }

    @Test
    void logout_invokesSubjectLogoutAndReturnsSuccess() {
        try (MockedStatic<SecurityUtils> ms = mockStatic(SecurityUtils.class)) {
            Subject subject = mock(Subject.class);
            ms.when(SecurityUtils::getSubject).thenReturn(subject);

            CommJSON ret = op.logout();

            verify(subject).logout();
            assertTrue(ret.checkSuc());
        }
    }
}