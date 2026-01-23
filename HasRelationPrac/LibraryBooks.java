package HasRelationPrac;
class Book{
	private String title;
	public Book(String title) {
        this.title = title;
    }
    
    public String getTitle() {
        return title;
    }
}

public class LibraryBooks {
	private String name;
	private Book[] books;
	
	public LibraryBooks(String name) {
		this.name = name;
		loadBooks();
	}
	
	public void loadBooks() {
		books = new Book[3];
		books[0] = new Book("Java Programming");
		books[1] = new Book("Data Structure And Algo");
		books[2] = new Book("Gen AI");
		System.out.println("Books loaded");
	}
	
	public void displayBooks() {
        System.out.println("Library: " + name);
        for(int i = 0; i < books.length; i++) {
            System.out.println((i+1) + ". " + books[i].getTitle());
        }
    }
	
	public static void main(String[] args) {
        LibraryBooks library = new LibraryBooks("City Library");
        library.displayBooks();
    }
}
