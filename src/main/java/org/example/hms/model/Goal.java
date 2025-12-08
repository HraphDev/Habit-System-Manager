package org.example.hms.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Goal {
    private int id;
    private String title;
    private String description;
    private LocalDate deadline;
    private List<Habit> habits = new ArrayList<>();
    private User user;

    public Goal(String title, String description, LocalDate deadline, User user) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.user = user;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDeadline() { return deadline; }
    public List<Habit> getHabits() { return habits; }
    public User getUser() { return user; }

    public void addHabit(Habit habit) { habits.add(habit); }
    public double calculateProgress() {
        if (habits.isEmpty()) return 0;
        double sum = habits.stream().mapToDouble(Habit::getProgress).sum();
        return sum / habits.size();
    }
}
