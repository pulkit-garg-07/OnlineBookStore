package Entities;

public class User {
    String id;
    String name;
    Subscription subscription;
    boolean isAdmin;

    public User(String id, String name, boolean isAdmin) {
        this.id = id;
        this.name = name;
        this.subscription = new Subscription();
        this.isAdmin = isAdmin;
    }

    public boolean isPremium(){
        return this.subscription.isActive();
    }

    public void upgradeSubscription(SubscriptionType type){
        this.subscription.renew(type);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public boolean isAdmin() {
        return isAdmin;
    }
}
