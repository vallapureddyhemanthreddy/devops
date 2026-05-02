package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Add a new task
    public void addTask(String title, String description, String priority) {
        Task task = new Task(nextId++, title, description, priority);
        tasks.add(task);
        System.out.println("Task added: " + task.getTitle());
    }

    // View all tasks
    public void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("\n--- All Tasks ---");
        for (Task t : tasks) {
            System.out.println(t);
        }
        System.out.println("-----------------\n");
    }

    // Update task status
    public boolean updateStatus(int id, String newStatus) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setStatus(newStatus);
                System.out.println("Status updated for task ID: " + id);
                return true;
            }
        }
        System.out.println("Task not found with ID: " + id);
        return false;
    }

    // Update task priority
    public boolean updatePriority(int id, String newPriority) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setPriority(newPriority);
                System.out.println("Priority updated for task ID: " + id);
                return true;
            }
        }
        System.out.println("Task not found with ID: " + id);
        return false;
    }

    // Delete a task
    public boolean deleteTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                tasks.remove(t);
                System.out.println("Task deleted with ID: " + id);
                return true;
            }
        }
        System.out.println("Task not found with ID: " + id);
        return false;
    }

    // Get task by ID
    public Task getTaskById(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    // Get all tasks list
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Get total count
    public int getTaskCount() {
        return tasks.size();
    }
}
