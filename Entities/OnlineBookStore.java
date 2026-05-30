package Entities;

public class OnlineBookStore {
    BookEngine bookEngine = new BookEngine();
    UserEngine userEngine = new UserEngine();
    ReadEngine readEngine = new ReadEngine(bookEngine, userEngine);

}
