package lab5;

public class BorrowingBookResult {
	private boolean isSuccess;
	private String borrowingMessage;

	public BorrowingBookResult(boolean isSuccess, String borrowingMessage) {
		this.isSuccess = isSuccess;
		this.borrowingMessage = borrowingMessage;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public boolean getIsSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean success) {
		this.isSuccess = success;
	}

	public String getMessage() {
		return borrowingMessage;
	}

	public String getBorrowingMessage() {
		return borrowingMessage;
	}

	public void setBorrowingMessage(String message) {
		this.borrowingMessage = message;
	}

	public String toString() {
		return "Success: " + isSuccess + ": " + borrowingMessage;
	}
}
