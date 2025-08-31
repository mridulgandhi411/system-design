package Iterator_Design_Pattern;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Client {
    public static void main(String[] args) {
        //provides a way to iterate over a collection and hides imp from client.
        //java collections also use this internally

        List<Book> books = List.of(
                new Book("Science"),
                new Book("DSA"),
                new Book("Design"),
                new Book("Faltu")
        );

        Library library = new Library(books);
        Iterator itr = library.createIterator();

        while(itr.hasNext()) {
            System.out.println(((Book)itr.next()).getBookName());
        }
    }
}
