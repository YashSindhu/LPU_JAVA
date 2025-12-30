package OopFundamentals;

public class BookCntDriver {
	public static void main(String[] args) {
		BookCnt b = new BookCnt();
		b.setBookCnt(100);
		System.out.println("Updated book count: "+b.getBookCnt());
	}
}
