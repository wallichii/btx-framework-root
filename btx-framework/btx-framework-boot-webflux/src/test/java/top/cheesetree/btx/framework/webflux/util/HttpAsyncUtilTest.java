package top.cheesetree.btx.framework.webflux.util;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link HttpAsyncUtil} pure/static helpers (no real network I/O).
 */
class HttpAsyncUtilTest {

    @Test
    void opRequestHead_nullAddsDefaultJsonHeaders() {
        HttpHeaders h = HttpAsyncUtil.opRequestHead(null);
        assertEquals("application/json", h.getFirst(HttpHeaders.CONTENT_TYPE));
        assertEquals("application/json", h.getFirst(HttpHeaders.ACCEPT));
    }

    @Test
    void opRequestHead_customWithoutContentType_getsDefaults() {
        HashMap<String, String> m = new HashMap<>();
        m.put("X-Trace", "1");
        HttpHeaders h = HttpAsyncUtil.opRequestHead(m);
        assertEquals("1", h.getFirst("X-Trace"));
        assertEquals("application/json", h.getFirst(HttpHeaders.CONTENT_TYPE));
    }

    @Test
    void opRequestHead_respectsProvidedContentType() {
        HashMap<String, String> m = new HashMap<>();
        m.put(HttpHeaders.CONTENT_TYPE, "text/plain");
        HttpHeaders h = HttpAsyncUtil.opRequestHead(m);
        assertEquals("text/plain", h.getFirst(HttpHeaders.CONTENT_TYPE));
    }

    @Test
    void getWebClient_isCachedByKey() {
        WebClient c1 = HttpAsyncUtil.getWebClient("http://127.0.0.1", 5);
        WebClient c2 = HttpAsyncUtil.getWebClient("http://127.0.0.1", 5);
        assertNotNull(c1);
        assertSame(c1, c2);
    }

    @Test
    void httpReqDto_equality() {
        HttpAsyncUtil.HttpReqDTO a = HttpAsyncUtil.HttpReqDTO.builder().https(false).timeout(5).build();
        HttpAsyncUtil.HttpReqDTO b = HttpAsyncUtil.HttpReqDTO.builder().https(false).timeout(5).build();
        HttpAsyncUtil.HttpReqDTO c = HttpAsyncUtil.HttpReqDTO.builder().https(true).timeout(5).build();
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertEquals(Boolean.FALSE, a.getHttps());
    }
}