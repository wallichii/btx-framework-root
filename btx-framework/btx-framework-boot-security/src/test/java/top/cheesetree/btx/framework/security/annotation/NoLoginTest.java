package top.cheesetree.btx.framework.security.annotation;

import org.junit.jupiter.api.Test;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for the {@link NoLogin} annotation metadata and runtime retention.
 */
class NoLoginTest {

    @NoLogin
    static class AnnotatedClass {
        @NoLogin
        void annotatedMethod() {
        }
    }

    @Test
    void hasRuntimeRetention() {
        Retention retention = NoLogin.class.getAnnotation(Retention.class);
        assertNotNull(retention);
        assertArrayEquals(new RetentionPolicy[]{RetentionPolicy.RUNTIME}, new RetentionPolicy[]{retention.value()});
    }

    @Test
    void targetsMethodAndType() {
        Target target = NoLogin.class.getAnnotation(Target.class);
        assertNotNull(target);
        ElementType[] types = target.value();
        boolean hasMethod = false;
        boolean hasType = false;
        for (ElementType t : types) {
            if (t == ElementType.METHOD) {
                hasMethod = true;
            }
            if (t == ElementType.TYPE) {
                hasType = true;
            }
        }
        org.junit.jupiter.api.Assertions.assertTrue(hasMethod && hasType);
    }

    @Test
    void discoverableAtRuntime() throws NoSuchMethodException {
        assertNotNull(AnnotatedClass.class.getAnnotation(NoLogin.class));
        assertNotNull(AnnotatedClass.class.getDeclaredMethod("annotatedMethod").getAnnotation(NoLogin.class));
    }
}