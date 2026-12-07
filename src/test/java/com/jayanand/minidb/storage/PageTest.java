package com.jayanand.minidb.storage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PageTest {
    
    @Test 
    void shouldCreatePageWithCorrectId() {
        Page page = new Page(5);

        assertEquals(5, page.getPageID());
    }

    @Test
    void shouldHaveCorrectPageSize() {

    Page page = new Page(0);

    assertEquals(4096, page.getData().length);
}
}
