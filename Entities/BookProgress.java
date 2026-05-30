package Entities;

public class BookProgress {
    private Book book;
    Page currentPage;

    public BookProgress(Book book) {
        this.book = book;
        this.currentPage = this.book.getPages().get(1);
    }
    public void save(int pageNumber){
        this.currentPage = this.book.getPages().get(pageNumber);
    }
    public Page getCurrentPage(){
        return this.currentPage;
    }
}
