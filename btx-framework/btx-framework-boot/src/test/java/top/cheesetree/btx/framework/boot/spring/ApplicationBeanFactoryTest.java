package top.cheesetree.btx.framework.boot.spring;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ApplicationBeanFactory}.
 */
class ApplicationBeanFactoryTest {

    @AfterEach
    void resetHolder() {
        new ApplicationBeanFactory().setApplicationContext(null);
    }

    @Test
    void setApplicationContext_populatesStaticAccessor() {
        ApplicationContext ctx = mock(ApplicationContext.class);
        new ApplicationBeanFactory().setApplicationContext(ctx);
        assertSame(ctx, ApplicationBeanFactory.getApplicationContext());
    }

    @Test
    void getBeanByName_delegatesToContext() {
        ApplicationContext ctx = mock(ApplicationContext.class);
        Object bean = new Object();
        when(ctx.getBean("myBean")).thenReturn(bean);
        new ApplicationBeanFactory().setApplicationContext(ctx);
        assertSame(bean, ApplicationBeanFactory.getBean("myBean"));
        verify(ctx).getBean("myBean");
    }

    @Test
    void getBeanByType_delegatesToContext() {
        ApplicationContext ctx = mock(ApplicationContext.class);
        CharSequence bean = "hello";
        when(ctx.getBean(CharSequence.class)).thenReturn(bean);
        new ApplicationBeanFactory().setApplicationContext(ctx);
        assertSame(bean, ApplicationBeanFactory.getBean(CharSequence.class));
    }

    @Test
    void getBeanByNameAndType_delegatesToContext() {
        ApplicationContext ctx = mock(ApplicationContext.class);
        CharSequence bean = "hi";
        when(ctx.getBean("greeting", CharSequence.class)).thenReturn(bean);
        new ApplicationBeanFactory().setApplicationContext(ctx);
        assertSame(bean, ApplicationBeanFactory.getBean("greeting", CharSequence.class));
    }
}