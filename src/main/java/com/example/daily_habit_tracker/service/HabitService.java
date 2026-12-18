
package com.example.daily_habit_tracker.service;

import com.example.daily_habit_tracker.entity.Habit;
import com.example.daily_habit_tracker.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service   //@Service tells Spring this class contains business logic.
public class HabitService {

    private final HabitRepository habitRepository;  //HabitRepository lets the service communicate with the database.

    public HabitService(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    // Get all habits
    public List<Habit> getAllHabits() {
        return habitRepository.findAll();  //findAll() retrieves all habits from MySQL.
    }
}
