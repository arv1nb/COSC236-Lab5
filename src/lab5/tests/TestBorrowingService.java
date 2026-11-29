package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestBorrowingService {
    @Test void borrowAndReturnWork() {
        Book book = new PaperBook("Dune");
        Member member = new Member("Alice", BorrowingService.getInstance());
        assertTrue(member.borrowBook(book).isSuccess());
        assertFalse(book.getIsAvailable());
        assertEquals(1, member.borrowedBooksCount());
        assertTrue(member.returnBook(book).isSuccess());
        assertTrue(book.getIsAvailable());
        assertEquals(0, member.borrowedBooksCount());
    }
    @Test void rejectsDuplicateUnavailableAndFourthBook() {
        BorrowingService service = BorrowingService.getInstance();
        Member alice = new Member("Alice", service);
        Member bob = new Member("Bob", service);
        Book a = new PaperBook("A"), b = new EBook("B"), c = new AudioBook("C"), d = new PaperBook("D");
        assertTrue(alice.borrowBook(a).isSuccess());
        assertFalse(alice.borrowBook(a).isSuccess());
        assertFalse(bob.borrowBook(a).isSuccess());
        assertTrue(alice.borrowBook(b).isSuccess());
        assertTrue(alice.borrowBook(c).isSuccess());
        assertFalse(alice.borrowBook(d).isSuccess());
        assertFalse(bob.returnBook(a).isSuccess());
        assertTrue(alice.returnBook(a).isSuccess());
        assertFalse(alice.returnBook(a).isSuccess());
    }
}
