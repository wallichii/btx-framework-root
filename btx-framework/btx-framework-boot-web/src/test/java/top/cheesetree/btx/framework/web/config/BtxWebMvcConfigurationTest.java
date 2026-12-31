package top.cheesetree.btx.framework.web.config;

import com.alibaba.fastjson2.support.spring6.http.converter.FastJsonHttpMessageConverter;
import org.junit.jupiter.api.Test;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link BtxWebMvcConfiguration#configureMessageConverters}.
 */
class BtxWebMvcConfigurationTest {

    @Test
    void appendsFastJsonConverter_whenNoJacksonConverterPresent() {
        BtxWebMvcConfiguration config = new BtxWebMvcConfiguration();
        ReflectionTestUtils.setField(config, "btxWebProperties", new BtxWebProperties());

        List<HttpMessageConverter<?>> converters = new ArrayList<>();
        converters.add(new StringHttpMessageConverter());

        config.configureMessageConverters(converters);

        assertEquals(2, converters.size());
        assertTrue(converters.get(1) instanceof FastJsonHttpMessageConverter);
    }
}