package org.example.hms.model;

import java.time.LocalDateTime;

public class Reward {
    private int id;
    private String title;
    private String description;
    private Habit habit;
    private User user;
    private boolean claimed;
    private LocalDateTime claimedAt;

    public Reward(String title, String description, Habit habit, User user) {
        this.title = title;
        this.description = description;
        this.habit = habit;
        this.user = user;
        this.claimed = false;
    }

    public boolean isClaimed() { return claimed; }
    public Habit getHabit() { return habit; }
    public User getUser() { return user; }

    public void claimReward() {
        if (!claimed) {
            claimed = true;
            claimedAt = LocalDateTime.now();
        }
    }
}
