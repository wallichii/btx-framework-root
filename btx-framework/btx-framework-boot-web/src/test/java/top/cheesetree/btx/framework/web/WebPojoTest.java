package top.cheesetree.btx.framework.web;

import org.junit.jupiter.api.Test;
import top.cheesetree.btx.framework.web.config.BtxWebProperties;
import top.cheesetree.btx.framework.web.model.dto.FileInfoDTO;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic accessor/defaults tests for web POJOs.
 */
class WebPojoTest {

    @Test
    void btxWebPropertiesDefaults() {
        BtxWebProperties props = new BtxWebProperties();
        assertEquals("yyyy-MM-dd HH:mm:ss", props.getDateformat());
        assertTrue(props.isWritedateusedateformat());
        props.setDateformat("yyyy/MM/dd");
        props.setWritedateusedateformat(false);
        assertEquals("yyyy/MM/dd", props.getDateformat());
        assertEquals(false, props.isWritedateusedateformat());
    }

    @Test
    void fileInfoDtoAccessors() {
        FileInfoDTO info = new FileInfoDTO();
        info.setFilename("a.txt");
        info.setFilekey("upload");
        info.setFiledata("hello".getBytes());
        assertEquals("a.txt", info.getFilename());
        assertEquals("upload", info.getFilekey());
        assertArrayEquals("hello".getBytes(), info.getFiledata());
    }
}