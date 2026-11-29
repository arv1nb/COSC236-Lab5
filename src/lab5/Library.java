package lab5;

import java.util.ArrayList;
import java.util.Iterator;

public class Library {
	private ArrayList<Book> catalog = new ArrayList<>(); // Book dependency
	private ArrayList<Member> members = new ArrayList<>(); // Member dependency

	public Member findMemberByName(String name) {
		for (Member member : members) {
			if (member.getName().equals(name)) {
				return member; // Return the found member
			}
		}
		return null; // Return null if not found
	}

	public Book findBookByTitle(String title) {
		 for (Book book : catalog) {
	           if (book.getTitle().equals(title)) {
	               return book; // Return the found book
	           }
	       }
	       return null; // Return null if not found
	}

	public void addMember(Member member) {
		if (member != null)
			members.add(member);
	}

	public void addBook(Book book) {
		if (book != null)
			catalog.add(book);
	}

	public void removeMember(String name) {
		removeMember(findMemberByName(name));
	}

	public void removeMember(Member member) {
		if (member != null) {
			member.returnAllBooks(); // return all member's books to the library
			members.remove(member);
		}
	}

	public void removeBook(String title) {
		removeBook(findBookByTitle(title));  // book stays with the member who has it
	}

	public void removeBook(Book book) {
		if (book != null)
		catalog.remove(book); // book stays with the member who has it
	}

	public void showMembers() {
		Iterator<Member> it = members.iterator();
		while (it.hasNext())
			System.out.println(it.next());
	}

	public void showBooks() {
		Iterator<Book> it = catalog.iterator();
		while (it.hasNext())
			System.out.println(it.next()); // book.toString()
	}

	public int booksCount() {
		return catalog.size();
	}

	public int membersCount() {
		return members.size();
	}
}
