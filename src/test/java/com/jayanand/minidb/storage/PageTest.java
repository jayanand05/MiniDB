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

    @Test 
    void shouldRejectNegativePageId() {

        assertThrows(IllegalArgumentException.class, () -> new Page(-1));
    }

    @Test 
    void shouldReadAndWriteInteger() {
        //Arrange
        Page page = new Page(0);

        //Act
        page.writeInt(0, 27);

        //Assert
        assertEquals(27, page.readInt(0));

    }

    @Test 
    void shouldStartClean() {
        Page page = new Page(0);

        assertFalse(page.isDirty());
    }

      @Test 
    void shouldBecomeDirtyAfterWrite() {
        Page page = new Page(0);

        page.writeInt(0, 27);

        assertTrue(page.isDirty());
    }

    @Test 
    void shouldBecomeCleanAfterMarkClean() {
        Page page = new Page(0);

        page.writeInt(0, 27);
        page.markClean();

        assertFalse(page.isDirty());
    }

    @Test 
    void shouldProtectInternalData() {
        Page page = new Page(0);
        page.writeInt(0, 27);

        byte[] externalData = page.getData();
        externalData[3] = 25;

        assertEquals(27, page.readInt(0));
    }
}
