package Entities;

import java.util.List;

public class Book {
    private String title;
    private String author;
    private BookCategory category;
    private boolean isPremium;
    private List<Page> pages;

    public Book(String title, String author, BookCategory category, boolean isPremium, List<Page> pages) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.isPremium = isPremium;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public BookCategory getCategory() {
        return category;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public List<Page> getPages() {
        return pages;
    }

    public Page readPage(int pageNumber) {
        return this.pages.get(pageNumber);
    }
}
