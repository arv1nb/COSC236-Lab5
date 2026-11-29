package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import lab5.*;

class TestController {
    @Test void controllerAddsBooksAndMembers() {
        LibrarianController controller = new LibrarianController();
        controller.addPaperBook("Paper");
        controller.addEBook("Electronic");
        controller.addAudioBook("Audio");
        controller.addMember("Alice");
        assertInstanceOf(PaperBook.class, controller.getLibrary().findBookByTitle("Paper"));
        assertInstanceOf(EBook.class, controller.getLibrary().findBookByTitle("Electronic"));
        assertInstanceOf(AudioBook.class, controller.getLibrary().findBookByTitle("Audio"));
        assertNotNull(controller.getLibrary().findMemberByName("Alice"));
    }
}
