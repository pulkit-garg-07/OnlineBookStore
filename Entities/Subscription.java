package Entities;

import java.time.Duration;
import java.time.LocalDateTime;

public class Subscription {
    private SubscriptionType type;
    private LocalDateTime startDateTime;

    public Subscription() {
        this.type = SubscriptionType.ONE_MONTH;
        this.startDateTime = LocalDateTime.now();
    }
    public boolean isActive(){
        if(type.equals(SubscriptionType.FREE))
            return false;
        LocalDateTime endDateTime = null;
        if(type.equals(SubscriptionType.ONE_MONTH)){
            endDateTime = startDateTime.plusDays(30);
        }
        if(type.equals(SubscriptionType.ONE_YEAR)){
            endDateTime = startDateTime.plusYears(1);
        }
        return endDateTime.isAfter(LocalDateTime.now());
    }

    public void renew(SubscriptionType type){
        startDateTime = LocalDateTime.now();
        this.type = type;
    }

    public SubscriptionType getType() {
        return type;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }
}
