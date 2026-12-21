
package com.example.daily_habit_tracker.service;

import com.example.daily_habit_tracker.entity.Habit;
import com.example.daily_habit_tracker.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    // Add a new habit
    public Habit createHabit(Habit habit) {
        return habitRepository.save(habit);
    }

    // Get a habit by ID
    public Optional<Habit> getHabitById(Long id) {  //It handles situations where a habit might not exist in the database.
        return habitRepository.findById(id);
    }

    // Update an existing habit
    public Habit updateHabit(Long id, Habit updatedHabit) {
        Habit existingHabit = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        existingHabit.setName(updatedHabit.getName());
        existingHabit.setDescription(updatedHabit.getDescription());
        existingHabit.setCompleted(updatedHabit.isCompleted());

        return habitRepository.save(existingHabit);
    }

    // Delete a habit
    public void deleteHabit(Long id) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        habitRepository.delete(habit);
    }

}
