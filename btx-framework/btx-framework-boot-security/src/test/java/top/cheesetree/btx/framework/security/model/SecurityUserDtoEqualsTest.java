package top.cheesetree.btx.framework.security.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Unit tests for the uid-based {@link SecurityUserDTO#equals(Object)}.
 */
class SecurityUserDtoEqualsTest {

    static class TestUser extends SecurityUserDTO {
    }

    private TestUser user(String uid) {
        TestUser u = new TestUser();
        u.setUid(uid);
        return u;
    }

    @Test
    void sameUid_areEqual() {
        assertEquals(user("u1"), user("u1"));
    }

    @Test
    void differentUid_notEqual() {
        assertNotEquals(user("u1"), user("u2"));
    }

    @Test
    void bothBlankUid_areEqual() {
        assertEquals(user(null), user(null));
    }

    @Test
    void blankVsNonBlank_notEqual() {
        assertNotEquals(user("u1"), user(null));
        assertNotEquals(user(null), user("u1"));
    }

    @Test
    void notEqualToForeignType() {
        assertNotEquals(user("u1"), "u1");
    }

    @Test
    void accessorsRoundTrip() {
        TestUser u = new TestUser();
        u.setLoginName("admin");
        u.setName("管理员");
        u.setEmail("a@b.com");
        assertEquals("admin", u.getLoginName());
        assertEquals("管理员", u.getName());
        assertEquals("a@b.com", u.getEmail());
    }
}