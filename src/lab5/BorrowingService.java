package lab5;

public class BorrowingService implements BorrowingServiceAPI {
	private static BorrowingService instance = new BorrowingService();
	private int borrowingLimit = 3;

	private BorrowingService() {
	}

	public static BorrowingService getInstance() {
		return instance;
	}

	public int getBorrowingLimit() {
		return borrowingLimit;
	}

	@Override
	public BorrowingBookResult borrowBook(Member member, Book book) {
		if (member == null)
			return new BorrowingBookResult(false, "Borrowing failed: member was not found.");
		if (book == null)
			return new BorrowingBookResult(false, "Borrowing failed: book was not found.");
		if (member.hasBorrowed(book))
			return new BorrowingBookResult(false, "Borrowing failed: this member has already borrowed this book.");
		if (!book.getIsAvailable())
			return new BorrowingBookResult(false, "Borrowing failed: this book is currently unavailable.");
		if (member.borrowedBooksCount() >= borrowingLimit)
			return new BorrowingBookResult(false, "Borrowing failed: the member has reached the limit of 3 books.");
		member.addBorrowedBook(book);
		book.setIsAvailable(false);
		return new BorrowingBookResult(true, "Book borrowed successfully: " + book.getTitle());
	}

	@Override
	public BorrowingBookResult returnBook(Member member, Book book) {
		if (member == null)
			return new BorrowingBookResult(false, "Return failed: member was not found.");
		if (book == null)
			return new BorrowingBookResult(false, "Return failed: book was not found.");
		if (!member.hasBorrowed(book))
			return new BorrowingBookResult(false, "Return failed: this member has not borrowed this book.");
		member.removeBorrowedBook(book);
		book.setIsAvailable(true);
		return new BorrowingBookResult(true, "Book returned successfully: " + book.getTitle());
	}
}
