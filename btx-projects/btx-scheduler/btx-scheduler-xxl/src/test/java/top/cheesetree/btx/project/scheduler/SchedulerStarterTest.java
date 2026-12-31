package top.cheesetree.btx.project.scheduler;

import com.xxl.job.core.executor.impl.XxlJobSpringExecutor;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import top.cheesetree.btx.project.scheduler.config.SchedulerProperties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link SchedulerStarter#xxlJobExecutor()}.
 */
class SchedulerStarterTest {

    @Test
    void xxlJobExecutor_mapsProperties() {
        SchedulerProperties props = new SchedulerProperties();
        props.setAppname("btx-app");
        props.setPort(9999);
        props.setLogRetentionDays(30);
        props.setAdminAddresses("http://localhost:8080/xxl-job-admin");

        SchedulerStarter starter = new SchedulerStarter();
        ReflectionTestUtils.setField(starter, "schedulerProperties", props);

        XxlJobSpringExecutor executor = starter.xxlJobExecutor();
        assertNotNull(executor);
        assertEquals("btx-app", executor.getAppname());
        assertEquals(9999, executor.getPort());
    }
}