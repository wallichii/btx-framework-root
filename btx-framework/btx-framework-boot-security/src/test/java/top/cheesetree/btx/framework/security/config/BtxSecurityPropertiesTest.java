package top.cheesetree.btx.framework.security.config;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxSecurityProperties}.
 */
class BtxSecurityPropertiesTest {

    @Test
    void defaults() {
        BtxSecurityProperties props = new BtxSecurityProperties();
        assertEquals("", props.getErrorPath());
        assertEquals("", props.getLoginPath());
        assertEquals("", props.getNoAuthPath());
        assertEquals("", props.getExpirePath());
        assertNotNull(props.getContextInterceptorExcludePathPatterns());
        assertTrue(props.getContextInterceptorExcludePathPatterns().isEmpty());
    }

    @Test
    void setters() {
        BtxSecurityProperties props = new BtxSecurityProperties();
        props.setLoginPath("/login");
        props.setNoAuthPath("/unauth");
        props.setExpirePath("/expire");
        props.setErrorPath("/error");
        props.setContextInterceptorExcludePathPatterns(List.of("/actuator/**"));
        assertEquals("/login", props.getLoginPath());
        assertEquals("/unauth", props.getNoAuthPath());
        assertEquals("/expire", props.getExpirePath());
        assertEquals("/error", props.getErrorPath());
        assertEquals(List.of("/actuator/**"), props.getContextInterceptorExcludePathPatterns());
    }
}