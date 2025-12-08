package org.example.hms.model;

import java.time.LocalDateTime;

public class MicroAction {
    private int id;
    private String title;
    private boolean done;
    private Habit habit;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public MicroAction(String title, Habit habit) {
        this.title = title;
        this.habit = habit;
        this.createdAt = LocalDateTime.now();
        this.done = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public Habit getHabit() { return habit; }

    public void markAsDone() {
        this.done = true;
        this.completedAt = LocalDateTime.now();
    }

    public void markAsUndone() {
        this.done = false;
        this.completedAt = null;
    }
}
