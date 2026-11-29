package lab5;

public class AudioBook implements Book {
	private String title;
	private boolean isAvailable;

	public AudioBook(String title) {
		this.title = title;
		this.isAvailable = true;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean getIsAvailable() {
		return isAvailable;
	}

	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public String toString() {
		return "AudioBook: " + title;
	}

}