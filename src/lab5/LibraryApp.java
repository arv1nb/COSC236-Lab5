package lab5;

public class LibraryApp {
	// Create Controller, It will create an empty Library
	private static LibrarianController librarian = new LibrarianController();

	// Some functions for the Assignment
	private static void addMember(String name) {
		librarian.addMember(name);
	}

	private static void addBook(String title) {
		librarian.addBook(title);
	}

	private static void borrowBook(String title, String name) {
		librarian.borrowBookByMember(title, name);
	}

	private static void returnBook(String title, String name) {
		librarian.returnBookByMember(title, name);
	}

	public static void main(String[] args) {
		System.out.println(" *** Library management system demo *** ");
		// Adding one book, see the Sequence diagram in the lab document.
		addBook("Dune");

		addMember("Alice"); // 1. Add a member
		borrowBook("Dune", "Alice"); // 2. Borrow a book
		returnBook("Dune", "Alice"); // 3. Return book

		// Adding some books to the catalog
		System.out.println("\n *** Adding different book types:");
		librarian.addPaperBook("1984");
		librarian.addEBook("Digital Minimalism");
		librarian.addAudioBook("The Hobbit");

		// Adding members to the library
		librarian.addMember("Bob");
		librarian.borrowBookByMember("1984", "Alice");
		librarian.borrowBookByMember("Digital Minimalism", "Alice");
		librarian.borrowBookByMember("The Hobbit", "Bob"); 
		librarian.showMemberBooks("Alice");
		librarian.showMemberBooks("Bob");
	}
}
