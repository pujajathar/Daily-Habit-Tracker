package com.example.daily_habit_tracker.controller;
import com.example.daily_habit_tracker.entity.Habit;
import com.example.daily_habit_tracker.service.HabitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "http://localhost:5173")
public class HabitController {

        private final HabitService habitService;

        public HabitController(HabitService habitService) {
            this.habitService = habitService;
        }

        // Get all habits
        @GetMapping
        public List<Habit> getAllHabits() {
            return habitService.getAllHabits();
        }

        // Create a new habit
        @PostMapping
        public Habit createHabit(@RequestBody Habit habit) {
            return habitService.createHabit(habit);
        }

        // Get a habit by ID
        @GetMapping("/{id}")
        public Habit getHabitById(@PathVariable Long id) {
            return habitService.getHabitById(id)
                    .orElseThrow(() -> new RuntimeException("Habit not found"));
        }

        // Update an existing habit
        @PutMapping("/{id}")
        public Habit updateHabit(@PathVariable Long id, @RequestBody Habit updatedHabit) {
            return habitService.updateHabit(id, updatedHabit);
        }


        // Delete a habit
        @DeleteMapping("/{id}")
        public void deleteHabit(@PathVariable Long id) {
            habitService.deleteHabit(id);
        }

}


