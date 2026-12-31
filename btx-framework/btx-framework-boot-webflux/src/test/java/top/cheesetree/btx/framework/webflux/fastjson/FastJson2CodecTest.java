package top.cheesetree.btx.framework.webflux.fastjson;

import org.junit.jupiter.api.Test;
import org.springframework.core.ResolvableType;
import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for media-type support of {@link FastJson2Reader} / {@link FastJson2Writer}.
 */
class FastJson2CodecTest {

    private final ResolvableType anyType = ResolvableType.forClass(Object.class);

    @Test
    void readerMediaTypes() {
        assertTrue(new FastJson2Reader().getReadableMediaTypes().contains(MediaType.APPLICATION_JSON));
    }

    @Test
    void writerMediaTypes() {
        assertTrue(new FastJson2Writer().getWritableMediaTypes().contains(MediaType.APPLICATION_JSON));
    }

    @Test
    void canReadMatchesJsonAndNull() {
        FastJson2Reader reader = new FastJson2Reader();
        assertTrue(reader.canRead(anyType, MediaType.APPLICATION_JSON));
        assertTrue(reader.canRead(anyType, null));
        assertFalse(reader.canRead(anyType, MediaType.TEXT_PLAIN));
    }

    @Test
    void canWriteMatchesJsonAndNull() {
        FastJson2Writer writer = new FastJson2Writer();
        assertTrue(writer.canWrite(anyType, MediaType.APPLICATION_JSON));
        assertTrue(writer.canWrite(anyType, null));
        assertFalse(writer.canWrite(anyType, MediaType.APPLICATION_PDF));
    }
}