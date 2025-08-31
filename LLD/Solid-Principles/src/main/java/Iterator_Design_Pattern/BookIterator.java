package Iterator_Design_Pattern;

import java.util.List;

public class BookIterator implements Iterator{

    List<Book> books;
    private int index;

    public BookIterator(List<Book> books) {
        this.index=0;
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return this.index < this.books.size();
    }

    @Override
    public Object next() {
        if(hasNext()) {
            return this.books.get(index++);
        }
        return null;
    }
}
