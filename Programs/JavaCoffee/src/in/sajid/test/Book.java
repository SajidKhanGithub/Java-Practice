package in.sajid.test;
/*There are multiple records of books with (title, author, publication year). 
 * We have to write Java 8 code to filter all books that were published after 2010.*/
public class Book {
	
	 private String title;
	    private String author;
	    private int publicationYear;
	    Book(String title, String author, int publicationYear) {
	        this.title = title;
	        this.author = author;
	        this.publicationYear = publicationYear;
	    }
	    public String getTitle() {
	        return title;
	    }
	    public String getAuthor() {
	        return author;
	    }
	    public int getPublicationYear() {
	        return publicationYear;
	    }

}
