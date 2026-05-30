
// Online Book Store

// Functional Requirements:
// Online book store should have books in different tiers: FREE / PREMIUM
// Users can purchase subscription and upgrade from Free to PREMIUM  and can read PREMIUM books
// search the books based on different filters: search by Category, Author, Name, etc.
// admin should be able to add books
// system should bookmark and save progress for each user for each book.


// Flow:
// user -> search by different filters -> return book
// admin -> add/delete book
// user -> purchase subscription -> upgrade from FREE to PREMIUM
// user -> read book -> start from page 1
// user -> turn page : left/right (system should save progress)

// Entities:
// User
// Book
// Page
// BookProgress
// Subscription


//        User
//- id
//- name
//- Subscription
//- isAdmin
//+ isPremium() -> boolean
//+ upgradeSubscription(subscriptionType) -> void
//
//
//        Subscription
//- type: SubscriptionType
//- startDate
//+ isActive() -> boolean
//+ renew(type)
//
//
//SubsciptionType
//- FREE, ONE_MONTH, ONE_YEAR
//
//        Book
//- title
//- author
//- category: BookCategory
//- isPremium
//- pages: Pages[]
//+ readPage(number) -> Page
//
//
//
//        BookCategory
//- ROMANCE, DRAMA, ACTION, HORROR
//
//
//        Page
//- number
//- text
//
//
//        BookProgress
//- book: Book
//- user: User
//- currentPage: Page
//
//
//        OnlineBookStore
//
//- BookEngine
//- ReadEngine
//- UserEngine
//
//
//
//        BookEngine
//- books: Books[]
//+ getBooksByFilters(filters) -> Books[]
//+ addBooks(books: Book[], userId) -> void
//+ deleteBook(book: Book, userId) -> void
//+ getBookById(id) -> Book
//
//
//
//        UserEngine
//- users: Users[]
//+ renewUserSubscription(userId, subscriptionType) -> void
//+ getUserById(id) -> User
//
//
//        ReadEngine
//- BookEngine
//- UserEngine
//- progresses: Map<key("userId:bookId"), BookProgress>
//        + readBook(userId, bookId) -> Page
//+ turnPage(userId, bookId, direction: LEFT|RIGHT) -> Page
//
//
import Entities.OnlineBookStore;
public class Main{
    public static void main(String[] args){
        OnlineBookStore bookStore = new OnlineBookStore();
        System.out.println("yes");
    }
}