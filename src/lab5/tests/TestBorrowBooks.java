package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestBorrowBooks {
    @Test void memberCanBorrowAndReturnBook() {
        Member member = new Member("Alice", BorrowingService.getInstance());
        Book book = new PaperBook("Dune");
        assertTrue(member.borrowBook(book).isSuccess());
        assertFalse(book.getIsAvailable());
        assertTrue(member.returnBook(book).isSuccess());
        assertTrue(book.getIsAvailable());
    }
}
