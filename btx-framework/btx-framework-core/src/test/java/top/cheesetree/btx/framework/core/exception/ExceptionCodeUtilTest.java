package top.cheesetree.btx.framework.core.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ExceptionCodeUtil}.
 *
 * @author van
 */
class ExceptionCodeUtilTest {

    @Test
    void generateExceptionCode_withDefaultDefcode_returnsConcatenatedCode() {
        // 3-arg overload uses "0000" as reserved defcode
        String code = ExceptionCodeUtil.generateExceptionCode("SYS", "BUS", "1234");
        assertEquals("SYS-BUS00001234", code);
    }

    @Test
    void generateExceptionCode_withExplicitDefcode_returnsConcatenatedCode() {
        String code = ExceptionCodeUtil.generateExceptionCode("SYS", "BUS", "0001", "9999");
        assertEquals("SYS-BUS00019999", code);
    }

    @Test
    void generateExceptionCode_throwsWhenDefcodeLengthInvalid() {
        assertThrows(SystemException.class,
                () -> ExceptionCodeUtil.generateExceptionCode("SYS", "BUS", "001", "1234"));
    }

    @Test
    void generateExceptionCode_throwsWhenErrcodeLengthInvalid() {
        assertThrows(SystemException.class,
                () -> ExceptionCodeUtil.generateExceptionCode("SYS", "BUS", "0000", "123"));
    }

    @Test
    void generateExceptionCode_throwsWhenAnyInputBlank() {
        assertThrows(SystemException.class,
                () -> ExceptionCodeUtil.generateExceptionCode("", "BUS", "0000", "1234"));
        assertThrows(SystemException.class,
                () -> ExceptionCodeUtil.generateExceptionCode("SYS", "   ", "0000", "1234"));
        assertThrows(SystemException.class,
                () -> ExceptionCodeUtil.generateExceptionCode(null, "BUS", "0000", "1234"));
    }

    @Test
    void isBlank_matchesExpectedWhitespaceBehaviour() {
        assertTrue(ExceptionCodeUtil.isBlank(null));
        assertTrue(ExceptionCodeUtil.isBlank(""));
        assertTrue(ExceptionCodeUtil.isBlank("   "));
        assertFalse(ExceptionCodeUtil.isBlank("a"));
    }

    @Test
    void isNotBlank_isInverseOfIsBlank() {
        assertTrue(ExceptionCodeUtil.isNotBlank("a"));
        assertFalse(ExceptionCodeUtil.isNotBlank("  "));
        assertFalse(ExceptionCodeUtil.isNotBlank(null));
    }
}