package top.cheesetree.btx.framework.web.util;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.web.model.dto.FileInfoDTO;

import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration-style unit tests for {@link HttpUtil} against an in-process local HTTP server
 * (loopback only, no external network).
 */
class HttpUtilTest {

    private static HttpServer server;
    private static String base;

    @BeforeAll
    static void startServer() throws Exception {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/500", ex -> {
            byte[] b = "oops".getBytes(StandardCharsets.UTF_8);
            ex.sendResponseHeaders(500, b.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(b);
            }
        });
        server.createContext("/", ex -> {
            String method = ex.getRequestMethod();
            String path = ex.getRequestURI().getPath();
            byte[] body = ex.getRequestBody().readAllBytes();
            String resp = method + "|" + path + "|" + new String(body, StandardCharsets.UTF_8);
            byte[] out = resp.getBytes(StandardCharsets.UTF_8);
            ex.sendResponseHeaders(200, out.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(out);
            }
        });
        server.start();
        base = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterAll
    static void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void httpGet_returnsResponseBody() {
        assertEquals("GET|/hello|", HttpUtil.httpGet(base + "/hello"));
    }

    @Test
    void httpGet_non2xx_throwsServerError() {
        // NOTE: Spring RestClient's default status handler throws on 5xx, so HttpUtil's
        // non-2xx "return empty" branch is effectively unreachable for error statuses.
        assertThrows(org.springframework.web.client.HttpServerErrorException.class,
                () -> HttpUtil.httpGet(base + "/500"));
    }

    @Test
    void httpPostJson_echoesBody() {
        String r = HttpUtil.httpPostJson(base + "/p", "{\"a\":1}");
        assertTrue(r.startsWith("POST|/p|"));
        assertTrue(r.contains("\"a\":1"));
    }

    @Test
    void httpAjaxPost_sendsFormParams() {
        HashMap<String, String> form = new HashMap<>();
        form.put("k1", "v1");
        form.put("k2", "v2");
        String r = HttpUtil.httpAjaxPost(base + "/f", form);
        assertTrue(r.startsWith("POST|/f|"));
        assertTrue(r.contains("k1=v1"));
    }

    @Test
    void httpPut_usesPutMethod() {
        String r = HttpUtil.httpPut(base + "/u", "{\"x\":1}", new HashMap<>(), 5000);
        assertTrue(r.startsWith("PUT|/u|"));
    }

    @Test
    void httpDel_usesDeleteMethod() {
        String r = HttpUtil.httpDel(base + "/d", "{}", new HashMap<>(), 5000);
        assertTrue(r.startsWith("DELETE|/d|"));
    }

    @Test
    void httpUploadFile_sendsMultipart() {
        FileInfoDTO info = new FileInfoDTO();
        info.setFilename("up.txt");
        info.setFilekey("fkey");
        info.setFiledata("FILEDATA".getBytes(StandardCharsets.UTF_8));
        String r = HttpUtil.httpUploadFile(base + "/upload", info);
        assertTrue(r.contains("POST"));
        assertTrue(r.contains("FILEDATA"));
    }

    @Test
    void builderFactories_returnNonNull() {
        assertNotNull(HttpUtil.getRestClient("http://127.0.0.1", 1000));
        assertNotNull(HttpUtil.getRestTemplate("http://127.0.0.1", 1000));
    }

    @Test
    void uploadNullInfo_returnsEmpty() {
        assertEquals("", HttpUtil.httpUploadFile(base + "/upload", null));
    }
}