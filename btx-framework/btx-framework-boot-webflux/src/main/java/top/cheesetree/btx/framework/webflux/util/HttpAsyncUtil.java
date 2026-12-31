package top.cheesetree.btx.framework.webflux.util;

import io.netty.channel.ChannelOption;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.netty.http.client.HttpClient;
import top.cheesetree.btx.framework.core.http.TlsMode;
import top.cheesetree.btx.framework.core.model.ValueObject;

import javax.net.ssl.SSLException;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Author: van
 * @Date: 2021/8/27 10:05
 * @Description: TODO
 */
@Slf4j
public class HttpAsyncUtil {
    private static final Map<HttpReqDTO, WebClient> webClientMap = new ConcurrentHashMap<>();

    private final static int DEF_TIMEOUT = 10000;
    private final static int DEF_CON_TIMEOUT = 5000;
    private final static int DEF_FILE_TIMEOUT = 60000;

    public static Flux<byte[]> httpAsyncGet(String url) {
        return httpAsyncGet(url, null, DEF_TIMEOUT);
    }

    public static Flux<byte[]> httpAsyncGet(String url, TlsMode tlsMode) {
        return httpAsyncGet(url, null, DEF_TIMEOUT, tlsMode);
    }

    public static Flux<byte[]> httpAsyncGet(String url, int to) {
        return httpAsyncGet(url, null, to);
    }

    public static Flux<byte[]> httpAsyncGet(String url, int to, TlsMode tlsMode) {
        return httpAsyncGet(url, null, to, tlsMode);
    }

    public static Flux<byte[]> httpAsyncGet(String url, HashMap<String, String> headers) {
        return httpAsyncGet(url, headers, DEF_TIMEOUT);
    }

    public static Flux<byte[]> httpAsyncGet(String url, HashMap<String, String> headers, TlsMode tlsMode) {
        return httpAsyncGet(url, headers, DEF_TIMEOUT, tlsMode);
    }

    public static Flux<byte[]> httpAsyncPostJson(String url, String pa) {
        return httpAsyncPostJson(url, pa, DEF_TIMEOUT);
    }

    public static Flux<byte[]> httpAsyncPostJson(String url, HashMap<String, String> headers, String pa) {
        return httpAsyncPost(url, pa, headers, DEF_TIMEOUT);
    }

    public static Flux<byte[]> httpAsyncPostJson(String url, String pa, int to) {
        return httpAsyncPostJson(url, pa, to, TlsMode.VERIFY);
    }

    public static Flux<byte[]> httpAsyncPostJson(String url, String pa, int to, TlsMode tlsMode) {
        HashMap<String, String> headers = new HashMap<String, String>();
        headers.put(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        return httpAsyncPost(url, pa, headers, to, tlsMode);
    }

    /**
     * get方法
     */
    public static Flux<byte[]> httpAsyncGet(String url, HashMap<String, String> headers, int to) {
        return httpAsyncRequest(url, "", headers, to, TlsMode.VERIFY, HttpMethod.GET);
    }

    public static Flux<byte[]> httpAsyncGet(String url, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpAsyncRequest(url, "", headers, to, tlsMode, HttpMethod.GET);
    }

    public static <T> Flux<byte[]> httpAsyncPost(String url, T params, HashMap<String, String> headers, int to) {
        return httpAsyncRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.POST);
    }

    public static <T> Flux<byte[]> httpAsyncPost(String url, T params, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpAsyncRequest(url, params, headers, to, tlsMode, HttpMethod.POST);
    }

    public static <T> Flux<byte[]> httpAsyncPut(String url, HashMap<String, String> headers, T params) {
        return httpAsyncRequest(url, params, headers, DEF_FILE_TIMEOUT, TlsMode.VERIFY, HttpMethod.PUT);
    }

    public static <T> Flux<byte[]> httpAsyncPut(String url, T params, HashMap<String, String> headers, int to) {
        return httpAsyncRequest(url, params, headers, to, TlsMode.VERIFY, HttpMethod.PUT);
    }

    public static <T> Flux<byte[]> httpAsyncPut(String url, T params, HashMap<String, String> headers, int to, TlsMode tlsMode) {
        return httpAsyncRequest(url, params, headers, to, tlsMode, HttpMethod.PUT);
    }

    public static <T> Flux<byte[]> httpAsyncDel(String url, HashMap<String, String> headers, T params) {
        return httpAsyncRequest(url, params, headers, DEF_FILE_TIMEOUT, TlsMode.VERIFY, HttpMethod.DELETE);
    }

    public static <T> Flux<byte[]> httpAsyncRequest(String url, T params, HashMap<String, String> headers, int to,
                                                    HttpMethod method) {
        return httpAsyncRequest(url, params, headers, to, TlsMode.VERIFY, method);
    }

    public static <T> Flux<byte[]> httpAsyncRequest(String url, T params, HashMap<String, String> headers, int to,
                                                    TlsMode tlsMode, HttpMethod method) {
        return getWebClient(url, to, tlsMode).method(method).uri(url).headers(h -> h.addAll(opRequestHead(headers))).bodyValue(params).retrieve().bodyToFlux(byte[].class).onErrorResume(Flux::error);
    }

    public static HttpHeaders opRequestHead(HashMap<String, String> headers) {
        HttpHeaders header = new HttpHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                header.add(entry.getKey(), entry.getValue());
            }
        }

        if (headers == null || !headers.containsKey(HttpHeaders.CONTENT_TYPE)) {
            header.put(HttpHeaders.CONTENT_TYPE, Collections.singletonList(MediaType.APPLICATION_JSON_VALUE));
            header.put(HttpHeaders.ACCEPT, Collections.singletonList(MediaType.APPLICATION_JSON_VALUE));
        }

        return header;
    }

    /**
     * @deprecated 拼写错误，请使用 {@link #opRequestHead(HashMap)}
     */
    @Deprecated
    public static HttpHeaders opRequsetHead(HashMap<String, String> headers) {
        return opRequestHead(headers);
    }

    public static WebClient getWebClient(String url, int timeout) {
        return getWebClient(url, timeout, TlsMode.VERIFY);
    }

    public static WebClient getWebClient(String url, int timeout, TlsMode tlsMode) {
        return getWebClient(url, timeout, 1024 * 1024, tlsMode);
    }

    public static WebClient getWebClient(String url, int timeout, int maxResponseSize) {
        return getWebClient(url, timeout, maxResponseSize, TlsMode.VERIFY);
    }

    public static WebClient getWebClient(String url, int timeout, int maxResponseSize, TlsMode tlsMode) {
        boolean isHttps = url != null && url.startsWith("https");
        boolean insecure = tlsMode == TlsMode.INSECURE;
        WebClient webClient;

        HttpReqDTO r = HttpReqDTO.builder().https(isHttps).insecure(insecure).timeout(timeout).maxResponseSize(maxResponseSize).build();
        if (webClientMap.containsKey(r)) {
            webClient = webClientMap.get(r);
        } else {
            HttpClient httpClient;
            if (isHttps) {
                SslContext context;
                try {
                    if (insecure) {
                        log.warn("TLS 证书校验已针对该请求关闭（信任所有证书）");
                        context = SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE).build();
                    } else {
                        context = SslContextBuilder.forClient().build();
                    }
                } catch (SSLException e) {
                    throw new RuntimeException(e);
                }

                httpClient =
                        HttpClient.create().option(ChannelOption.CONNECT_TIMEOUT_MILLIS, DEF_CON_TIMEOUT).responseTimeout(Duration.ofMillis(timeout)).secure(t -> t.sslContext(context));
            } else {
                httpClient =
                        HttpClient.create().option(ChannelOption.CONNECT_TIMEOUT_MILLIS, DEF_CON_TIMEOUT).responseTimeout(Duration.ofMillis(timeout));
            }

            ExchangeStrategies strategies = ExchangeStrategies.builder()
                    .codecs(configurer -> {
                        configurer.defaultCodecs().maxInMemorySize(maxResponseSize);
                    })
                    .build();

            webClient =
                    WebClient.builder().clientConnector(new ReactorClientHttpConnector(httpClient)).exchangeStrategies(strategies).build();
            webClientMap.put(r, webClient);
        }

        return webClient;
    }

    @Getter
    @Setter
    @Builder
    public static class HttpReqDTO implements ValueObject {
        Boolean https;
        Integer timeout;
        Integer maxResponseSize;
        Boolean insecure;

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HttpReqDTO that = (HttpReqDTO) o;
            return Objects.equals(https, that.https) && Objects.equals(timeout, that.timeout)
                    && Objects.equals(maxResponseSize, that.maxResponseSize)
                    && Objects.equals(insecure, that.insecure);
        }

        @Override
        public int hashCode() {
            return Objects.hash(https, timeout, maxResponseSize, insecure);
        }

    }

}