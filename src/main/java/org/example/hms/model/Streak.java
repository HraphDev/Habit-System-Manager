package org.example.hms.model;

import java.time.LocalDate;

public class Streak {
    private int id;
    private Habit habit;
    private User user;
    private int consecutiveDays;
    private LocalDate lastCompletedDate;

    public Streak(Habit habit, User user) {
        this.habit = habit;
        this.user = user;
        this.consecutiveDays = 0;
    }

    public int getConsecutiveDays() { return consecutiveDays; }
    public Habit getHabit() { return habit; }
    public User getUser() { return user; }

    public void updateStreak(boolean completedToday) {
        LocalDate today = LocalDate.now();
        if (completedToday) {
            if (lastCompletedDate != null && lastCompletedDate.plusDays(1).equals(today)) {
                consecutiveDays++;
            } else if (lastCompletedDate == null) {
                consecutiveDays = 1;
            } else {
                consecutiveDays = 1;
            }
            lastCompletedDate = today;
        } else {
            consecutiveDays = 0;
        }
    }

    public void resetStreak() { consecutiveDays = 0; }
}
