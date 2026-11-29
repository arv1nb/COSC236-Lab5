package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestRemoveMemberWithBooks {
    @Test void removingMemberReturnsTheirBorrowedBooks() {
        Library library = new Library();
        Member member = new Member("Alice", BorrowingService.getInstance());
        Book book = new PaperBook("Dune");
        library.addMember(member);
        library.addBook(book);
        assertTrue(member.borrowBook(book).isSuccess());
        library.removeMember("Alice");
        assertNull(library.findMemberByName("Alice"));
        assertTrue(book.getIsAvailable());
    }
}
