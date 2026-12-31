package top.cheesetree.btx.framework.core.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BtxException} hierarchy.
 */
class BtxExceptionTest {

    @Test
    void btxException_messageAndErrcode() {
        BtxException e = new BtxException("boom", "E001");
        assertEquals("boom", e.getMessage());
        assertEquals("E001", e.getErrcode());
    }

    @Test
    void btxException_causeConstructor() {
        Throwable cause = new IllegalStateException("root");
        BtxException e = new BtxException(cause);
        assertSame(cause, e.getCause());
        assertNull(e.getErrcode());
    }

    @Test
    void btxException_allCtorsPreserveErrcode() {
        Throwable cause = new RuntimeException("c");
        assertSame(cause, new BtxException("m", cause, "E1").getCause());
        assertEquals("E1", new BtxException("m", cause, "E1").getErrcode());
        assertEquals("E2", new BtxException(cause, "E2").getErrcode());
        assertEquals("E3", new BtxException("m", null, true, false, "E3").getErrcode());
    }

    @Test
    void btxException_setterUpdatesErrcode() {
        BtxException e = new BtxException();
        e.setErrcode("X-1");
        assertEquals("X-1", e.getErrcode());
    }

    @Test
    void systemAndBusinessExceptions_areBtxExceptions() {
        assertInstanceOf(BtxException.class, new SystemException("m", "S1"));
        assertInstanceOf(BtxException.class, new BusinessException("m", "B1"));
        assertEquals("S1", ((SystemException) new SystemException("m", "S1")).getErrcode());
        assertEquals("B1", ((BusinessException) new BusinessException("m", "B1")).getErrcode());
    }

    @Test
    void businessException_noArgCtor_leavesFieldsNull() {
        BusinessException e = new BusinessException();
        assertNull(e.getErrcode());
        assertNull(e.getMessage());
    }
}