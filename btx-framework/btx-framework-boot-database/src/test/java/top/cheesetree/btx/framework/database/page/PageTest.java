package top.cheesetree.btx.framework.database.page;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link Page} and {@link PageQuery}.
 */
class PageTest {

    @Test
    void defaults() {
        Page p = new Page();
        assertEquals(20, p.getPageSize());
        assertEquals(0, p.getPageIndex());
    }

    @Test
    void allArgsConstructor() {
        Page p = new Page(50, 3);
        assertEquals(50, p.getPageSize());
        assertEquals(3, p.getPageIndex());
    }

    @Test
    void setters() {
        Page p = new Page();
        p.setPageSize(15);
        p.setPageIndex(2);
        assertEquals(15, p.getPageSize());
        assertEquals(2, p.getPageIndex());
    }

    @Test
    void pageQuery_noArgInheritsDefaults() {
        PageQuery q = new PageQuery();
        assertEquals(20, q.getPageSize());
        assertEquals(0, q.getPageIndex());
        assertEquals(null, q.getSortField());
        assertEquals(null, q.getSortOrder());
    }

    @Test
    void pageQuery_fullArgs() {
        PageQuery q = new PageQuery(10, 2, "name", "asc");
        assertEquals(10, q.getPageSize());
        assertEquals(2, q.getPageIndex());
        assertEquals("name", q.getSortField());
        assertEquals("asc", q.getSortOrder());
    }

    @Test
    void pageQuery_fromPageCopiesPagination() {
        Page base = new Page(40, 7);
        PageQuery q = new PageQuery(base, "id", "desc");
        assertEquals(40, q.getPageSize());
        assertEquals(7, q.getPageIndex());
        assertEquals("id", q.getSortField());
        assertEquals("desc", q.getSortOrder());
    }
}