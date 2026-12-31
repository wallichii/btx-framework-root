package top.cheesetree.btx.framework.database.page;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for pagination maths in {@link PageResult}.
 */
class PageResultTest {

    @Test
    void defaultState_hasDefaultsAndZeroPageMaths() {
        PageResult<String> page = new PageResult<>();
        assertEquals(20, page.getPageSize());
        assertEquals(0, page.getPageIndex());
        assertEquals(0, page.getTotal());
        assertEquals(0, page.getPageCount());
        assertEquals(0, page.getLastPageIndex());
    }

    @ParameterizedTest(name = "total={0} pageSize={1} -> count={2} last={3}")
    @CsvSource({
            "0, 20, 0, 0",
            "10, 3, 4, 3",
            "9, 3, 3, 2",
            "1, 20, 1, 0",
            "20, 20, 1, 0",
            "21, 20, 2, 1",
            "100, 10, 10, 9"
    })
    void pageCountAndLastPageIndex(long total, long pageSize, long expectedCount, long expectedLastIndex) {
        PageResult<String> page = new PageResult<>();
        page.setTotal(total);
        page.setPageSize(pageSize);
        assertEquals(expectedCount, page.getPageCount());
        assertEquals(expectedLastIndex, page.getLastPageIndex());
    }

    @Test
    void constructorAssignsAllFields() {
        List<String> data = List.of("a", "b");
        PageResult<String> page = new PageResult<>(1, 10, 100, data);
        assertEquals(1, page.getPageIndex());
        assertEquals(10, page.getPageSize());
        assertEquals(100, page.getTotal());
        assertEquals(data, page.getData());
        assertEquals(10, page.getPageCount());
    }
}