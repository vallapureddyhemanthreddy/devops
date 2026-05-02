package com.taskmanager;

public class Task {
    private int id;
    private String title;
    private String description;
    private String status;   // TODO, IN_PROGRESS, DONE
    private String priority; // LOW, MEDIUM, HIGH

    public Task(int id, String title, String description, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "TODO";
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getPriority() { return priority; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(String status) { this.status = status; }
    public void setPriority(String priority) { this.priority = priority; }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Priority: " + priority + " | Status: " + status + " | Desc: " + description;
    }
}
