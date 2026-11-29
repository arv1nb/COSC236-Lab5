package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.BorrowingService;

class TestSingleton {
    @Test void onlyOneInstanceExists() {
        assertSame(BorrowingService.getInstance(), BorrowingService.getInstance());
    }
}
