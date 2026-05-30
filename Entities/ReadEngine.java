package Entities;

import java.util.HashMap;
import java.util.Map;

public class ReadEngine {
    private UserEngine userEngine;
    private BookEngine bookEngine;
    private Map<String, BookProgress> progresses;

    public ReadEngine(BookEngine bookEngine, UserEngine userEngine){
        this.bookEngine = bookEngine;
        this.userEngine = userEngine;
        this.progresses = new HashMap<>();
    }

    public Page readBook(String userId, String bookTitle) throws Exception {
        Book book = this.bookEngine.getBookByTitle(bookTitle);
        User user = this.userEngine.getUserById(userId);
        if(!user.isPremium() && book.isPremium())
            throw new Exception("user does not have active subscription to read this book");
        String key = generateKey(userId, bookTitle);
        BookProgress bookProgress = null;
        if(progresses.containsKey(key)){
            bookProgress = progresses.get(key);
        }
        else {
            bookProgress = new BookProgress(book);
            progresses.put(key, bookProgress);
        }
        return bookProgress.getCurrentPage();
    }

    public Page turnPage(String userId, String bookTitle, Direction direction) throws Exception {
        Book book = this.bookEngine.getBookByTitle(bookTitle);
        User user = this.userEngine.getUserById(userId);
        if(!user.isPremium() && book.isPremium())
            throw new Exception("user does not have active subscription to read this book");
        BookProgress bookProgress = progresses.get(generateKey(userId, bookTitle));
        int currentPageNumber = bookProgress.currentPage.getNumber();
        int newPageNumber = currentPageNumber + (direction.equals(Direction.LEFT)? -1: +1);
        if(newPageNumber < 1 || newPageNumber > book.getPages().size()) {
            throw new Exception("This Page doesnt exist");
        }
        bookProgress.save(newPageNumber);
        return bookProgress.getCurrentPage();
    }

    private String generateKey(String userId, String bookTitle){
        return userId+":"+bookTitle;
    }


}
