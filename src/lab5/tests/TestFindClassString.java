package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestFindClassString {
    @Test void findsBooksAndMembersByNameOrTitle() {
        Library library = new Library();
        Book book = new PaperBook("Dune");
        Member member = new Member("Alice", BorrowingService.getInstance());
        library.addBook(book);
        library.addMember(member);
        assertEquals(book, library.findBookByTitle("Dune"));
        assertEquals(member, library.findMemberByName("Alice"));
        assertNull(library.findBookByTitle("Missing"));
        assertNull(library.findMemberByName("Missing"));
    }
}
