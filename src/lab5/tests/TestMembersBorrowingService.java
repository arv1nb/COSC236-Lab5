package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestMembersBorrowingService {
    @Test void membersShareInjectedSingleton() {
        BorrowingService service = BorrowingService.getInstance();
        Member one = new Member("One", service), two = new Member("Two", service);
        assertSame(one.getBorrowingService(), two.getBorrowingService());
    }
}
