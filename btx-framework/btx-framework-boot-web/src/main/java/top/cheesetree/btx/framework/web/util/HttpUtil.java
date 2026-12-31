package top.cheesetree.btx.framework.web.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import top.cheesetree.btx.framework.core.http.TlsMode;
import top.cheesetree.btx.framework.web.model.dto.FileInfoDTO;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author: van
 * @Date: 2021/8/27 10:05
 * @Description: TODO
 */
@Slf4j
public class HttpUtil {
    private final static int DEF_TIMEOUT = 10000;
    private final static int DEF_CON_TIMEOUT = 5000;
    private final static int DEF_FILE_TIMEOUT = 60000;

    public static String httpGet(String url) {
        return httpGet(url, null, DEF_TIMEOUT);
    }

    public static String httpGet(String url, TlsMode tlsMode) {
        return httpGet(url, null, DEF_TIMEOUT, tlsMode);
    }

    public static String httpGet(String url, int to) {
        return httpGet(url, null, to);
    }

    public static String httpGet(String url, int to, TlsMode tlsMode) {
        return httpGet(url, null, to, tlsMode);
    }

    public static String httpGet(String url, HashMap<String, String> headers) {
        return httpGet(url, headers, DEF_TIMEOUT);
    }

    public static String httpGet(String url, HashMap<String, String> headers, TlsMode tlsMode) {
        return httpGet(url, headers, DEF_TIMEOUT, tlsMode);
    }


    public static String httpPostJson(String url, String pa) {
        return httpPostJson(url, pa, DEF_TIMEOUT);
    }

    public static String httpPostJson(String url, String pa, TlsMode tlsMode) {
        return httpPostJson(url, pa, DEF_TIMEOUT, tlsMode);
    }

    public static String httpPostJson(String url, HashMap<String, String> headers, String pa) {
        return httpPost(url, pa, headers, DEF_TIMEOUT);
    }

    public static String httpPostJson(String url, HashMap<String, String> headers, String pa, int to) {
        return httpPost(url, pa, headers, to);
    }

    public static String httpPostJson(String url, HashMap<String, String> headers, String pa, int to, TlsMode tlsMode) {
        return httpPost(url, pa, headers, to, tlsMode);
    }

    public static String httpPostJson(String url, String pa, int to) {
        HashMap<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        return httpPost(url, pa, headers, to);
    }

    public static String httpPostJson(String url, String pa, int to, TlsMode tlsMode) {
        HashMap<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        return httpPost(url, pa, headers, to, tlsMode);
    }

    public static String httpAjaxPost(String url, HashMap<String, String> pa) {
        return httpAjaxPost(url, pa, DEF_TIMEOUT);
    }

    public static String httpAjaxPost(String url, HashMap<String, String> pa, int to) {
        return httpAjaxPost(url, pa, to, TlsMode.VERIFY);
    }

    public static String httpAjaxPost(String url, HashMap<String, String> pa, int to, TlsMode tlsMode) {
        HashMap<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE);

        MultiValueMap<String, String> param = new LinkedMultiValueMap<>();

        if (pa != null) {
            for (Map.Entry<String, String> entry : pa.entrySet()) {
                param.add(entry.getKey(), entry.getValue());
            }
        }

        return httpPost(url, param, headers, to, tlsMode);
    }

    public static String httpUploadFile(String url, FileInfoDTO info) {
        return httpUploadFile(url, info, null, DEF_FILE_TIMEOUT);
    }

    public static String httpUploadFile(String url, FileInfoDTO info, HashMap<String, String> headers) {
        return httpUploadFile(url, info, headers, DEF_FILE_TIMEOUT);

    }

    public static String httpUploadFile(String url, FileInfoDTO info, HashMap<String, String> headers, int to) {
        return httpUploadFile(url, info, headers, to, TlsMode.VERIFY);
    }

    public static String httpUploadFile(String url, FileInfoDTO info, HashMap<String, String> headers, int to,
                                        TlsMode tlsMode) {
        String ret = "";

        if (info == null) {
            return "";
        }
        if (headers == null) {
            headers = new HashMap<>(1);
        }

        headers.put(HttpHeaders.CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE);
        String filekey = StringUtils.hasLength(info.getFilekey()) ? info.getFilekey() : "file";

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        ContentDisposition contentDisposition =
                ContentDisposition
                        .builder("form-data")
                        .filename(info.getFilename())
                        .name(filekey)
                        .build();

        params.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString());
        HttpEntity<Resource> fileEntity =
                new HttpEntity<>(new ByteArrayResource(info.getFiledata()), params);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add(filekey, fileEntity);
        RestTemplate restTemplate = getRestTemplate(url, to, tlsMode);
        HttpHeaders header = new HttpHeaders();

        for (Map.Entry<String, String> entry : headers.entrySet()) {
            header.add(entry.getKey(), entry.getValue());
        }

        HttpEntity<Object> httpEntity = new HttpEntity<>(body, header);
        ResponseEntity<String> res = restTemplate.exchange(url, HttpMethod.POST, httpEntity, String.class);
        if (res.getStatusCode().is2xxSuccessful()) {
            ret = res.getBody();
        } else {
            log.error("upload req error:url[{}] res[{}]", url, res);
        }

        return ret;
    }

    public static String httpGet(String url, HashMap<String, String> headers, int to) {
        return httpGet(url, headers, to, TlsMode.VERIFY);
    }

    public static String httpGet(String url, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        String ret = "";
        RestClient restClient = getRestClient(url, to, tlsMode);
        HttpHeaders header = new HttpHeaders();

        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                header.add(entry.getKey(), entry.getValue());
            }
        }

        ResponseEntity<String> res = restClient.get().uri(url).headers(httpHeaders -> {
            httpHeaders.putAll(header);
        }).retrieve().toEntity(String.class);
        if (res.getStatusCode().is2xxSuccessful()) {
            ret = res.getBody();
        } else {
            log.error("get req error:url[{}] res[{}]", url, res);
        }

        return ret;
    }

    public static <T> String httpPost(String url, T params, HashMap<String, String> headers, int to) {
        return httpRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.POST);
    }

    public static <T> String httpPost(String url, T params, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpRequest(url, params, headers, to, tlsMode, HttpMethod.POST);
    }


    public static <T> String httpPut(String url, HashMap<String, String> headers, T params) {
        return httpRequest(url, params, headers, DEF_FILE_TIMEOUT, TlsMode.VERIFY, HttpMethod.PUT);
    }

    public static <T> String httpPut(String url, T params, HashMap<String, String> headers, int to) {
        return httpRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.PUT);
    }

    public static <T> String httpPut(String url, T params, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpRequest(url, params, headers, to, tlsMode, HttpMethod.PUT);
    }

    public static <T> String httpDel(String url, HashMap<String, String> headers, T params) {
        return httpRequest(url, params, headers, DEF_FILE_TIMEOUT, TlsMode.VERIFY, HttpMethod.DELETE);
    }

    public static <T> String httpDel(String url, T params, HashMap<String, String> headers, int to) {
        return httpRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.DELETE);
    }

    public static <T> String httpDel(String url, T params, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpRequest(url, params, headers, to, tlsMode, HttpMethod.DELETE);
    }

    public static <T> String httpPatch(String url, HashMap<String, String> headers, T params) {
        return httpPatch(url, headers, params, DEF_FILE_TIMEOUT);
    }

    public static <T> String httpPatch(String url, HashMap<String, String> headers, T params, int to) {
        return httpRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.PATCH);
    }

    public static <T> String httpPatch(String url, HashMap<String, String> headers, T params, int to, TlsMode tlsMode) {
        return httpRequest(url, params, headers, to, tlsMode, HttpMethod.PATCH);
    }

    public static <T> String httpRequest(String url, T params, HashMap<String, String> headers, int to,
                                         HttpMethod method) {
        return httpRequest(url, params, headers, to, TlsMode.VERIFY, method);
    }

    public static <T> String httpRequest(String url, T params, HashMap<String, String> headers, int to,
                                         TlsMode tlsMode, HttpMethod method) {
        String ret = "";
        RestClient restClient = getRestClient(url, to, tlsMode);
        HttpHeaders header = new HttpHeaders();

        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                header.add(entry.getKey(), entry.getValue());
            }

            if (!headers.containsKey(HttpHeaders.CONTENT_TYPE)) {
                header.put(HttpHeaders.CONTENT_TYPE, List.of(MediaType.APPLICATION_JSON_VALUE));
                header.put(HttpHeaders.ACCEPT, List.of(MediaType.APPLICATION_JSON_VALUE));
            }
        }

        ResponseEntity<String> res = restClient.method(method).uri(url).headers(httpHeaders -> {
            httpHeaders.putAll(header);
        }).body(params).retrieve().toEntity(String.class);
        if (res.getStatusCode().is2xxSuccessful()) {
            ret = res.getBody();
        } else {
            log.error("REQ ERROR:URL[{}] RES[{}][{}]", url, res, res.getBody());
        }

        return ret;
    }

    public static RestClient getRestClient(String url, int timeout) {
        return getRestClient(url, timeout, TlsMode.VERIFY);
    }

    public static RestClient getRestClient(String url, int timeout, TlsMode tlsMode) {
        boolean isHttps = url != null && url.startsWith("https");
        RestClient restClient;

        List<HttpMessageConverter<?>> converters = new ArrayList<>();
        converters.add(new StringHttpMessageConverter(StandardCharsets.UTF_8));

        if (isHttps) {
            try {
                restClient =
                        RestClient.builder().requestFactory(getSSLFactory(timeout, tlsMode)).messageConverters(converters).build();
            } catch (KeyManagementException | NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        } else {
            JdkClientHttpRequestFactory hrf = new JdkClientHttpRequestFactory(HttpClient.newBuilder()
                    .connectTimeout(Duration.ofMillis(timeout))
                    .build());
            hrf.setReadTimeout(timeout);
            restClient = RestClient.builder().requestFactory(hrf).messageConverters(converters).build();
        }

        return restClient;
    }

    private static JdkClientHttpRequestFactory getSSLFactory(int timeout, TlsMode tlsMode) throws NoSuchAlgorithmException,
            KeyManagementException {

        HttpClient.Builder builder = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(timeout));

        // 仅当显式选择 INSECURE 时才跳过证书校验；默认 VERIFY 使用 JDK 标准信任库校验
        if (tlsMode == TlsMode.INSECURE) {
            log.warn("TLS 证书校验已针对该请求关闭（信任所有证书）");
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(
                    null,
                    new TrustManager[]{new X509TrustManager() { // 自定义信任管理器（不校验证书）
                        @Override
                        public void checkClientTrusted(X509Certificate[] chain, String authType) {

                        }

                        @Override
                        public X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }

                        @Override
                        public void checkServerTrusted(X509Certificate[] certs, String authType) {
                        }
                    }},
                    java.security.SecureRandom.getInstanceStrong()
            );
            builder.sslContext(sslContext);
        }

        JdkClientHttpRequestFactory hcr = new JdkClientHttpRequestFactory(builder.build());
        hcr.setReadTimeout(Duration.ofMillis(timeout));

        return hcr;
    }

    public static RestTemplate getRestTemplate(String url, int timeout) {
        return getRestTemplate(url, timeout, TlsMode.VERIFY);
    }

    public static RestTemplate getRestTemplate(String url, int timeout, TlsMode tlsMode) {
        boolean isHttps = url != null && url.startsWith("https");
        RestTemplate restTemplate;
        if (isHttps) {
            try {
                restTemplate = new RestTemplate(getSSLFactory(timeout, tlsMode));
            } catch (KeyManagementException | NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        } else {
            SimpleClientHttpRequestFactory hrf = new SimpleClientHttpRequestFactory();
            hrf.setConnectTimeout(DEF_CON_TIMEOUT);
            hrf.setReadTimeout(timeout);
            restTemplate = new RestTemplate(hrf);
        }

        restTemplate.getMessageConverters().forEach(httpMessageConverter -> {
            if (httpMessageConverter instanceof StringHttpMessageConverter) {
                ((StringHttpMessageConverter) httpMessageConverter).setDefaultCharset(StandardCharsets.UTF_8);
            }
        });

        return restTemplate;
    }

    /**
     * @deprecated 拼写错误，请使用 {@link #getRestTemplate(String, int)}
     */
    @Deprecated
    public static RestTemplate geRestTemplate(String url, int timeout) {
        return getRestTemplate(url, timeout);
    }

}