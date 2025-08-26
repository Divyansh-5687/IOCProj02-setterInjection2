package com.nt.beans;

import java.time.LocalDateTime;

public class WishMessageGenerator {
    
    // setter injection dependency
    private LocalDateTime dateTime;

    public WishMessageGenerator() {
        System.out.println("WishMessageGenerators :: 0-param constructor");
    }

    // setter method (for Spring to inject if needed)
    public void setDateTime(LocalDateTime dateTime) {
        System.out.println("WishMessageGenerators.setDateTime()");
        this.dateTime = dateTime;
    }

    // business method
    public String generateMessage(String user) {
        System.out.println("WishMessageGenerators.generateMessage()");

        // if Spring didn't inject, fallback to system time
        LocalDateTime now = (dateTime != null) ? dateTime : LocalDateTime.now();
        int hour = now.getHour(); // 0 to 23

        if (hour < 12) {
            return "GOOD MORNING::" + user;
        } else if (hour < 16) {
            return "GOOD AFTERNOON::" + user;
        } else if (hour < 20) {
            return "GOOD EVENING::" + user;
        } else {
            return "GOOD NIGHT::" + user;
        }
    }
}
