package lab5.tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    TestAddRemoveBooks.class,
    TestAddRemoveMembers.class,
    TestBookFactory.class,
    TestBorrowBooks.class,
    TestBorrowingService.class,
    TestController.class,
    TestFactoryMethod.class,
    TestFindClassString.class,
    TestLibrary.class,
    TestMembersBorrowingService.class,
    TestNotAvailableBook.class,
    TestRemoveMemberWithBooks.class,
    TestSingleton.class
})
public class AllTests {
}
