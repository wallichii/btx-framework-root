package top.cheesetree.btx.framework.web.handle;

import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindException;
import top.cheesetree.btx.framework.core.constants.BtxMessage;
import top.cheesetree.btx.framework.core.exception.BusinessException;
import top.cheesetree.btx.framework.core.exception.SystemException;
import top.cheesetree.btx.framework.core.json.CommJSON;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link BtxWebExceptionHandler}.
 */
class BtxWebExceptionHandlerTest {

    private final BtxWebExceptionHandler handler = new BtxWebExceptionHandler();

    @Test
    void businessException_mappedToBusiError() {
        CommJSON<String> ret = handler.errorHandler(new BusinessException("bad input", "E100"));
        assertEquals(BtxMessage.BUSI_ERROR.getCode(), ret.getRet());
        assertEquals("E100", ret.getSubcode());
        assertEquals("bad input", ret.getMsg());
    }

    @Test
    void systemException_mappedToSystemError() {
        CommJSON<String> ret = handler.errorHandler(new SystemException("db down", "S200"));
        assertEquals(BtxMessage.SYSTEM_ERROR.getCode(), ret.getRet());
        assertEquals("S200", ret.getSubcode());
    }

    @Test
    void unknownException_mappedToUnknownErrorWithReqId() {
        CommJSON<String> ret = handler.errorHandler(new IllegalStateException("boom"));
        assertEquals(BtxMessage.UNKOWN_ERROR.getCode(), ret.getRet());
        assertTrue(ret.getMsg().startsWith("未知错误"), "msg should carry reqid suffix");
    }

    @Test
    void bindException_collectsFieldErrors() {
        TestBean bean = new TestBean();
        BeanPropertyBindingResult binding = new BeanPropertyBindingResult(bean, "testBean");
        binding.rejectValue("name", "NotBlank", "name must not be blank");
        CommJSON<String> ret = handler.validationErrorHandler(new BindException(binding));
        assertEquals(BtxMessage.VALIDATE_ERROR.getCode(), ret.getRet());
        assertTrue(ret.getMsg().contains("name must not be blank"));
    }

    @Test
    void validationErrorHandler_nonBindException_usesUnknown() {
        CommJSON<String> ret = handler.validationErrorHandler(new RuntimeException("x"));
        assertEquals(BtxMessage.UNKOWN_ERROR.getCode(), ret.getRet());
    }

    static class TestBean {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}