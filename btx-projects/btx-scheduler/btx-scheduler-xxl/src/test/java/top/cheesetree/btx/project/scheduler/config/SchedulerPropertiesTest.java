package top.cheesetree.btx.project.scheduler.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link SchedulerProperties}.
 */
class SchedulerPropertiesTest {

    @Test
    void settersAndGetters() {
        SchedulerProperties p = new SchedulerProperties();
        p.setAdminAddresses("http://localhost:8080/xxl-job-admin");
        p.setAccessToken("token");
        p.setAppname("btx-app");
        p.setAddress("address");
        p.setIp("127.0.0.1");
        p.setPort(9999);
        p.setLogPath("/tmp/logs");
        p.setLogRetentionDays(30);

        assertEquals("http://localhost:8080/xxl-job-admin", p.getAdminAddresses());
        assertEquals("token", p.getAccessToken());
        assertEquals("btx-app", p.getAppname());
        assertEquals("127.0.0.1", p.getIp());
        assertEquals(9999, p.getPort());
        assertEquals(30, p.getLogRetentionDays());
    }

    @Test
    void dataEquality() {
        SchedulerProperties a = new SchedulerProperties();
        a.setAppname("x");
        SchedulerProperties b = new SchedulerProperties();
        b.setAppname("x");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}