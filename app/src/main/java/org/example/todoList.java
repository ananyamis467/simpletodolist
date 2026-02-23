package org.example;

import java.util.ArrayList;
import java.util.List;

//code
public class todoList {

    private static class Task {
        String name;
        boolean completed;

        Task(String name) {
            this.name = name;
            this.completed = false;
        }

        @Override
        public String toString() {
            return "[" + (completed ? "X" : " ") + "] " + name;
        }
    }

    private List<Task> tasks;

    public todoList() {
        tasks = new ArrayList<>();
    }

    // Adds a new task. Ignores null or blank strings
    public void add(String taskName) {
        if (taskName == null || taskName.trim().isEmpty()) {
            System.out.println("Cannot add an empty task.");
            return;
        }
        tasks.add(new Task(taskName.trim()));
        System.out.println("Added: \"" + taskName.trim() + "\"");
    }

    // Marks a task as complete by name (case-insensitive)
    public void complete(String taskName) {
        if (taskName == null || taskName.trim().isEmpty()) {
            System.out.println("Please provide a task name to complete.");
            return;
        }
        for (Task t : tasks) {
            if (t.name.equalsIgnoreCase(taskName.trim())) {
                if (t.completed) {
                    System.out.println("\"" + t.name + "\" is already completed.");
                } else {
                    t.completed = true;
                    System.out.println("Completed: \"" + t.name + "\"");
                }
                return;
            }
        }
        System.out.println("Task not found: \"" + taskName.trim() + "\"");
    }

    //shows all tasks (complete and incomplete)
    public void all() {
        if (tasks.isEmpty()) {
            System.out.println("Your todo list is empty.");
            return;
        }
        System.out.println("=== All Tasks ===");
        for (Task t : tasks) {
            System.out.println("  " + t);
        }
    }

    //Shows only completed tasks
    public List<Task> complete() {
        List<Task> completed = new ArrayList<>();
        for (Task t : tasks) {
            if (t.completed) completed.add(t);
        }
        System.out.println("=== Completed Tasks ===");
        if (completed.isEmpty()) {
            System.out.println("  No completed tasks.");
        } else {
            for (Task t : completed) {
                System.out.println("  " + t);
            }
        }
        return completed;
    }

    //Shows only incomplete tasks
    public List<Task> incomplete() {
        List<Task> incomplete = new ArrayList<>();
        for (Task t : tasks) {
            if (!t.completed) incomplete.add(t);
        }
        System.out.println("=== Incomplete Tasks ===");
        if (incomplete.isEmpty()) {
            System.out.println("  No incomplete tasks.");
        } else {
            for (Task t : incomplete) {
                System.out.println("  " + t);
            }
        }
        return incomplete;
    }

    // Clears all tasks
    public void clear() {
        tasks.clear();
        System.out.println("Todo list cleared.");
    }

    //Package-visible helpers for testing 

    int size() {
        return tasks.size();
    }

    boolean containsTask(String name) {
        for (Task t : tasks) {
            if (t.name.equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    boolean isCompleted(String name) {
        for (Task t : tasks) {
            if (t.name.equalsIgnoreCase(name)) return t.completed;
        }
        return false;
    }

}
