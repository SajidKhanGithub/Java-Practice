package in.sajid.test;

import java.util.ArrayList;
import java.util.List;

public class BookMain {

	public static void main(String[] args) {
		
		List<Book> book = new ArrayList<>();
        book.add(new Book("C Programming","C Author", 2011));
        book.add(new Book("Java Programming","Java Author",2003));
        book.add(new Book("Python Programming","Python Author",2015));
        book.add(new Book("React Programming","React Author", 2000));
        book.add(new Book("C++ Programming","C++ Author", 2002));
        
        book.stream()
        .filter(x -> x.getPublicationYear()>2010)
        		.forEach(x->System.out.println(x.getTitle()));
	}

}
