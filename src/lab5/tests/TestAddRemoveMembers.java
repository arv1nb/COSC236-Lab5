package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestAddRemoveMembers {
    @Test void addsAndRemovesMembers() {
        Library library = new Library();
        Member member = new Member("Alice", BorrowingService.getInstance());
        library.addMember(member);
        assertEquals(member, library.findMemberByName("Alice"));
        library.removeMember("Alice");
        assertNull(library.findMemberByName("Alice"));
    }
}
