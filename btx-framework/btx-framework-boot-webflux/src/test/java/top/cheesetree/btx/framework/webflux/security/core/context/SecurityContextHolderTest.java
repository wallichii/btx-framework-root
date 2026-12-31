package top.cheesetree.btx.framework.webflux.security.core.context;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.webflux.security.core.model.AuthenticationInfo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for {@link SecurityContextHolder} (ThreadLocal strategy).
 */
class SecurityContextHolderTest {

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void getContext_lazilyCreatesEmptyContext() {
        SecurityContextHolder.clearContext();
        SecurityContextImpl ctx = SecurityContextHolder.getContext();
        assertNotNull(ctx);
        assertNull(ctx.getAuthentication());
    }

    @Test
    void setContext_thenGetContext_returnsSameInstance() {
        SecurityContextImpl ctx = new SecurityContextImpl();
        AuthenticationInfo info = mock(AuthenticationInfo.class);
        ctx.setAuthentication(info);
        SecurityContextHolder.setContext(ctx);
        assertSame(ctx, SecurityContextHolder.getContext());
        assertSame(info, SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void clearContext_resetsToFreshContext() {
        SecurityContextImpl before = new SecurityContextImpl();
        SecurityContextHolder.setContext(before);
        SecurityContextHolder.clearContext();
        SecurityContextImpl after = SecurityContextHolder.getContext();
        assertNotNull(after);
        org.junit.jupiter.api.Assertions.assertNotSame(before, after);
        assertNull(after.getAuthentication());
    }

    @Test
    void createEmptyContext_andStrategy() {
        assertNotNull(SecurityContextHolder.createEmptyContext());
        assertNotNull(SecurityContextHolder.getContextHolderStrategy());
    }
}