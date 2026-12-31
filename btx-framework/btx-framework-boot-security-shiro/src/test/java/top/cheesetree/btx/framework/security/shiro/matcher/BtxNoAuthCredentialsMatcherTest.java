package top.cheesetree.btx.framework.security.shiro.matcher;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit test for {@link BtxNoAuthCredentialsMatcher}.
 */
class BtxNoAuthCredentialsMatcherTest {

    @Test
    void doCredentialsMatch_alwaysTrue() {
        assertTrue(new BtxNoAuthCredentialsMatcher().doCredentialsMatch(null, null));
    }
}