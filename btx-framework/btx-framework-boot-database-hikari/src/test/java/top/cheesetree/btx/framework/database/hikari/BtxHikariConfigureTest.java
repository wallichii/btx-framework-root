package top.cheesetree.btx.framework.database.hikari;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link BtxHikariConfigure} crypto helpers.
 */
class BtxHikariConfigureTest {

    @Test
    void md5Encode_matchesKnownVectors() throws Exception {
        assertEquals("900150983cd24fb0d6963f7d28e17f72", BtxHikariConfigure.MD5Encode("abc"));
        assertEquals("d41d8cd98f00b204e9800998ecf8427e", BtxHikariConfigure.MD5Encode(""));
    }

    @Test
    void encodeHex_producesLowerHex() {
        char[] digits = "0123456789abcdef".toCharArray();
        char[] hex = BtxHikariConfigure.encodeHex(new byte[]{(byte) 0x0a, (byte) 0xff}, digits);
        assertEquals("0aff", new String(hex));
    }

    @Test
    void aesRoundTrip_restoresPlaintext() throws Exception {
        byte[] iv = "0123456789abcdef".getBytes(StandardCharsets.UTF_8);
        byte[] cipher = BtxHikariConfigure.AESEncode("hello-btx", "secret-key", iv);
        byte[] plain = BtxHikariConfigure.AESDecode(cipher, "secret-key", iv);
        assertEquals("hello-btx", new String(plain, StandardCharsets.UTF_8));
    }
}