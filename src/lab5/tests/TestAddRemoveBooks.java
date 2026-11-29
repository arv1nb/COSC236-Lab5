package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestAddRemoveBooks {
    @Test void addsAndRemovesBooks() {
        Library library = new Library();
        Book book = new PaperBook("Dune");
        library.addBook(book);
        assertEquals(book, library.findBookByTitle("Dune"));
        library.removeBook("Dune");
        assertNull(library.findBookByTitle("Dune"));
    }
}
