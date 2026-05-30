package Entities;

import java.util.ArrayList;
import java.util.List;


public class BookEngine {
    List<Book> books;
    public BookEngine(){
        this.books = List.of(new Book("Thor", "Pulkit", BookCategory.ACTION, true, List.of(new Page("lorem epsum",1))));
    }
    public List<Book> getBooksByAuthor(String author){
        List<Book> result = new ArrayList<>();
        for(Book b: this.books){
            if(b.getAuthor().equals(author))
                result.add(b);
        }
        return result;
    }
    public List<Book> getBooksByCategory(BookCategory category){
        List<Book> result = new ArrayList<>();
        for(Book b: this.books){
            if(b.getCategory().equals(category))
                result.add(b);
        }
        return result;
    }
    public List<Book> getAllBooks(){
        return this.books;
    }

    public void addBooks(List<Book>books, User user) throws Exception {
        if(!user.isAdmin)
            throw new Exception("user does not have permission for this action");
        this.books.addAll(books);
    }
    public void deleteBook(Book book, User user) throws Exception {
        if(!user.isAdmin){
            throw new Exception("user does not have permission for this action");
        }
        this.books.remove(book);
    }
    public Book getBookByTitle(String title){
        return (Book) this.books.stream().filter(book -> book.getTitle().equals(title));
    }

}
