package Entities;

import java.util.List;

public class UserEngine {
    private final List<User> users;
    public UserEngine(){
        this.users = List.of(new User("1", "Pulkit", true));
    }
    public void renewSubscription(SubscriptionType type, String userId){
        User user = this.getUserById(userId);
        user.upgradeSubscription(type);
    }
    public List<User> getUsers() {
        return users;
    }
    public User getUserById(String userId){
        return (User) this.users.stream().filter(u -> u.getId().equals(userId));
    }
}
