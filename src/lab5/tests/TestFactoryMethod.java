package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestFactoryMethod {
    @Test void factoriesCreateCorrectTypes() {
        assertInstanceOf(PaperBook.class, new PaperBookFactory().createBook("P"));
        assertInstanceOf(EBook.class, new EBookFactory().createBook("E"));
        assertInstanceOf(AudioBook.class, new AudioBookFactory().createBook("A"));
    }
    @Test void factoryPreservesTitle() {
        Book book = new EBookFactory().createBook("Digital Book");
        assertEquals("Digital Book", book.getTitle());
    }
    @Test void controllerRejectsNullFactory() {
        LibrarianController controller = new LibrarianController();
        assertThrows(IllegalArgumentException.class, () -> controller.addBook(null, "Test"));
    }
    @Test void controllerAddsDifferentBookTypes() {
        LibrarianController controller = new LibrarianController();
        controller.addPaperBook("P"); controller.addEBook("E"); controller.addAudioBook("A");
        assertInstanceOf(PaperBook.class, controller.getLibrary().findBookByTitle("P"));
        assertInstanceOf(EBook.class, controller.getLibrary().findBookByTitle("E"));
        assertInstanceOf(AudioBook.class, controller.getLibrary().findBookByTitle("A"));
    }
}
