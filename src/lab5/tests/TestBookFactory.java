package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestBookFactory {
    @Test void createsEachBookType() {
        assertInstanceOf(PaperBook.class, new PaperBookFactory().createBook("Paper"));
        assertInstanceOf(EBook.class, new EBookFactory().createBook("Electronic"));
        assertInstanceOf(AudioBook.class, new AudioBookFactory().createBook("Audio"));
    }
    @Test void createdBookKeepsItsTitle() {
        Book book = new PaperBookFactory().createBook("Dune");
        assertEquals("Dune", book.getTitle());
    }
}
