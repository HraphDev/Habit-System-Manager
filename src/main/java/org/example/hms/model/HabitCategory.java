package org.example.hms.model;

import java.util.ArrayList;
import java.util.List;

public class HabitCategory {
    private int id;
    private String name;
    private List<Habit> habits = new ArrayList<>();

    public HabitCategory(String name) { this.name = name; }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Habit> getHabits() { return habits; }

    public void addHabit(Habit habit) { habits.add(habit); }
}
