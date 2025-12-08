package org.example.hms.model;

import java.util.ArrayList;
import java.util.List;

public class Habit {
    private int id;
    private String title;
    private String description;
    private Frequency frequency; // Enum: DAILY, WEEKLY, MONTHLY
    private double progress;
    private HabitCategory category;
    private List<MicroAction> microActions = new ArrayList<>();
    private List<Streak> streaks = new ArrayList<>();
    private List<Reward> rewards = new ArrayList<>();
    private User user;

    public Habit(String title, String description, Frequency frequency, User user, HabitCategory category) {
        this.title = title;
        this.description = description;
        this.frequency = frequency;
        this.user = user;
        this.category = category;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Frequency getFrequency() { return frequency; }
    public void setFrequency(Frequency frequency) { this.frequency = frequency; }

    public double getProgress() { return progress; }
    public void setProgress(double progress) { this.progress = progress; }

    public HabitCategory getCategory() { return category; }
    public void setCategory(HabitCategory category) { this.category = category; }

    public List<MicroAction> getMicroActions() { return microActions; }
    public List<Streak> getStreaks() { return streaks; }
    public List<Reward> getRewards() { return rewards; }
    public User getUser() { return user; }

    // Méthodes
    public void addMicroAction(MicroAction action) { microActions.add(action); }
    public double calculateProgress() {
        if (microActions.isEmpty()) return 0;
        long doneCount = microActions.stream().filter(MicroAction::isDone).count();
        progress = (doneCount * 100.0) / microActions.size();
        return progress;
    }
}
