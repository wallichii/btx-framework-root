package top.cheesetree.btx.framework.security.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Unit tests for the groupId-based {@link SecurityGroupDTO#equals(Object)}.
 */
class SecurityGroupDtoEqualsTest {

    static class TestGroup extends SecurityGroupDTO {
    }

    private TestGroup group(String groupId) {
        TestGroup g = new TestGroup();
        g.setGroupId(groupId);
        return g;
    }

    @Test
    void sameGroupId_areEqual() {
        assertEquals(group("g1"), group("g1"));
    }

    @Test
    void differentGroupId_notEqual() {
        assertNotEquals(group("g1"), group("g2"));
    }

    @Test
    void bothBlank_areEqual() {
        assertEquals(group(null), group(null));
    }

    @Test
    void notEqualToForeignType() {
        assertNotEquals(group("g1"), "g1");
    }

    @Test
    void accessorsRoundTrip() {
        TestGroup g = new TestGroup();
        g.setGroupCode("C001");
        g.setGroupName("研发");
        assertEquals("C001", g.getGroupCode());
        assertEquals("研发", g.getGroupName());
    }
}