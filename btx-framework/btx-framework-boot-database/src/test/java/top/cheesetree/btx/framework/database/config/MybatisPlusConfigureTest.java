package top.cheesetree.btx.framework.database.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link MybatisPlusConfigure}.
 */
class MybatisPlusConfigureTest {

    @Test
    void mysqlPaginationInnerInterceptor_returnsNewInstance() {
        assertNotNull(new MybatisPlusConfigure().mysqlPaginationInnerInterceptor());
    }

    @Test
    void mybatisPlusInterceptor_registersGivenInnerInterceptor() {
        PaginationInnerInterceptor pagination = new PaginationInnerInterceptor();
        MybatisPlusInterceptor interceptor = new MybatisPlusConfigure().mybatisPlusInterceptor(pagination);
        assertNotNull(interceptor);
        List<InnerInterceptor> inners = interceptor.getInterceptors();
        assertEquals(1, inners.size());
        assertSame(pagination, inners.get(0));
        assertInstanceOf(PaginationInnerInterceptor.class, inners.get(0));
    }
}