package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestLibrary {
    @Test void addFindRemoveBooksAndMembers() {
        Library library = new Library();
        Book book = new PaperBook("Dune");
        Member member = new Member("Alice", BorrowingService.getInstance());
        library.addBook(book); library.addMember(member);
        assertEquals(book, library.findBookByTitle("Dune"));
        assertEquals(member, library.findMemberByName("Alice"));
        library.removeBook("Dune"); library.removeMember("Alice");
        assertEquals(0, library.booksCount()); assertEquals(0, library.membersCount());
    }
    @Test void removingMemberReturnsBorrowedBooks() {
        Library library = new Library();
        Book book = new PaperBook("Dune");
        Member member = new Member("Alice", BorrowingService.getInstance());
        library.addBook(book); library.addMember(member);
        assertTrue(member.borrowBook(book).isSuccess());
        library.removeMember(member);
        assertTrue(book.getIsAvailable());
        assertEquals(0, member.borrowedBooksCount());
    }
}
