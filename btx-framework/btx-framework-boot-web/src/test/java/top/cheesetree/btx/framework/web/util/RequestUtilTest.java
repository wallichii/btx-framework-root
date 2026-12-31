package top.cheesetree.btx.framework.web.util;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link RequestUtil#isAjaxRequest}.
 */
class RequestUtilTest {

    @Test
    void acceptJson_isAjax() {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
        assertTrue(RequestUtil.isAjaxRequest(req));
    }

    @Test
    void requestedWithXmlHttpRequest_isAjax() {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.addHeader("X-Requested-With", "XMLHttpRequest");
        assertTrue(RequestUtil.isAjaxRequest(req));
    }

    @Test
    void uriEndsWithJsonOrXml_isAjax() {
        MockHttpServletRequest json = new MockHttpServletRequest();
        json.setRequestURI("/api/data.json");
        assertTrue(RequestUtil.isAjaxRequest(json));

        MockHttpServletRequest xml = new MockHttpServletRequest();
        xml.setRequestURI("/api/data.xml");
        assertTrue(RequestUtil.isAjaxRequest(xml));
    }

    @Test
    void ajaxParameter_isAjax() {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.setParameter("__ajax", "json");
        assertTrue(RequestUtil.isAjaxRequest(req));
    }

    @Test
    void plainRequest_isNotAjax() {
        MockHttpServletRequest req = new MockHttpServletRequest();
        req.setRequestURI("/index.html");
        assertFalse(RequestUtil.isAjaxRequest(req));
    }
}