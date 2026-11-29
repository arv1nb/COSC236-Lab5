package lab5;

import java.util.ArrayList;

 
public class Member {
	private String name;
	private ArrayList<Book> borrowedBooks = new ArrayList<>();  // Book class dependency
	private BorrowingServiceAPI borrowingService;

	public Member(String name, BorrowingServiceAPI service) {
		if (service == null)
			throw new IllegalArgumentException("Borrowing service cannot be null");
		this.name = name;
		this.borrowingService = service;
	}

	// Convenience constructor; application code uses constructor injection.
	public Member(String name) {
		this(name, BorrowingService.getInstance());
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<Book> getBorrowedBooks() {
	    return borrowedBooks;
	}

	public BorrowingServiceAPI getBorrowingService() {
		return borrowingService;
	}

	public String toString() {
		return "Member: " + name;
	}

	public BorrowingBookResult borrowBook(Book book) {
		BorrowingBookResult result = borrowingService.borrowBook(this, book);
		System.out.println(result);  // book.toString()
		return result;
	}

	public BorrowingBookResult returnBook(Book book) {
		BorrowingBookResult result = borrowingService.returnBook(this, book);
		System.out.println(result);  // book.toString()
		return result;
	}

	boolean hasBorrowed(Book book) {
		return borrowedBooks.contains(book);
	}

	void addBorrowedBook(Book book) {
		borrowedBooks.add(book);
	}

	void removeBorrowedBook(Book book) {
		borrowedBooks.remove(book);
	}

	public void listBorrowedBooks() {
		for (Book book : borrowedBooks)
			System.out.println(book);  // book.toString()
	}

	public int borrowedBooksCount() {
		return borrowedBooks.size();
	}

	public void returnAllBooks() {
		for (Book book : new ArrayList<>(borrowedBooks))
			returnBook(book);  // clear array of borrowed books
	}
}
