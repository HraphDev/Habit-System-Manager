package org.example.hms.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String username;
    private String email;
    private String passwordHash;
    private List<Habit> habits = new ArrayList<>();
    private List<Goal> goals = new ArrayList<>();
    private List<Streak> streaks = new ArrayList<>();
    private List<Reward> rewards = new ArrayList<>();

    public User(String username, String email, String passwordHash) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }



    public List<Habit> getHabits() { return habits; }
    public List<Goal> getGoals() { return goals; }
    public List<Streak> getStreaks() { return streaks; }
    public List<Reward> getRewards() { return rewards; }

    public void addHabit(Habit habit) { habits.add(habit); }
    public void addGoal(Goal goal) { goals.add(goal); }
    public void addStreak(Streak streak) { streaks.add(streak); }
    public void addReward(Reward reward) { rewards.add(reward); }
}
