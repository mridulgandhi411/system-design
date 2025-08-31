package Iterator_Design_Pattern;

import java.util.List;

public class Library implements Aggregate{

    //to be iterated
    private final List<Book> bookList;

    public Library(List<Book> books) {
        this.bookList = books;
    }

    @Override
    public Iterator createIterator() {
        return new BookIterator(this.bookList);
    }
}
