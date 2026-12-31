package top.cheesetree.btx.framework.database.hikari;

import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.framework.database.hikari.config.BtxDataSourceConfigure;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Unit tests for {@link BtxHikariBeanPostProcessor}.
 */
class BtxHikariBeanPostProcessorTest {

    private BtxHikariBeanPostProcessor processor(BtxDataSourceConfigure configure) {
        BtxHikariBeanPostProcessor bpp = new BtxHikariBeanPostProcessor();
        ReflectionTestUtils.setField(bpp, "btxDataSourceConfigure", configure);
        return bpp;
    }

    @Test
    void getSecretResult_decodesBase64AesPayload() throws Exception {
        String appid = "app1";
        String secretkey = "sec1";
        String plain = "dbPass!";

        String key = BtxHikariConfigure.MD5Encode(String.format("%s_%s_%s", appid, secretkey, appid));
        String iv = key.substring(3, 19);
        byte[] enc = BtxHikariConfigure.AESEncode(plain, key, iv.getBytes(StandardCharsets.UTF_8));
        String pwd = Base64.getUrlEncoder().encodeToString(enc);

        BtxHikariBeanPostProcessor bpp = new BtxHikariBeanPostProcessor();
        assertEquals(plain, bpp.getSecretResult(appid, secretkey, pwd));
    }

    @Test
    void nonHikariBean_returnedUnchanged() {
        BtxDataSourceConfigure cfg = new BtxDataSourceConfigure();
        cfg.setAppId("app");
        cfg.setSecretKey("sec");
        Object bean = new Object();
        assertSame(bean, processor(cfg).postProcessAfterInitialization(bean, "anyBean"));
    }

    @Test
    void hikariBeanWithoutConfig_returnedUnchanged() {
        BtxDataSourceConfigure cfg = new BtxDataSourceConfigure(); // appId/secretKey null
        HikariDataSource ds = new HikariDataSource();
        ds.setPassword("raw");
        Object out = processor(cfg).postProcessAfterInitialization(ds, "dataSource");
        assertSame(ds, out);
        assertEquals("raw", ds.getPassword());
    }

    @Test
    void hikariBeanWithConfig_decodesPassword() throws Exception {
        String appid = "app1";
        String secretkey = "sec1";
        String plain = "finalPass";

        String key = BtxHikariConfigure.MD5Encode(String.format("%s_%s_%s", appid, secretkey, appid));
        String iv = key.substring(3, 19);
        byte[] enc = BtxHikariConfigure.AESEncode(plain, key, iv.getBytes(StandardCharsets.UTF_8));
        String pwd = Base64.getUrlEncoder().encodeToString(enc);

        BtxDataSourceConfigure cfg = new BtxDataSourceConfigure();
        cfg.setAppId(appid);
        cfg.setSecretKey(secretkey);

        HikariDataSource ds = new HikariDataSource();
        ds.setPassword(pwd);
        processor(cfg).postProcessAfterInitialization(ds, "dataSource");
        assertEquals(plain, ds.getPassword());
    }
}