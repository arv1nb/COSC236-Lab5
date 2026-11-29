package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestNotAvailableBook {
    @Test void anotherMemberCannotBorrowUnavailableBook() {
        BorrowingService service = BorrowingService.getInstance();
        Member alice = new Member("Alice", service);
        Member bob = new Member("Bob", service);
        Book book = new PaperBook("Dune");
        assertTrue(alice.borrowBook(book).isSuccess());
        BorrowingBookResult result = bob.borrowBook(book);
        assertFalse(result.isSuccess());
        assertFalse(book.getIsAvailable());
    }
}
