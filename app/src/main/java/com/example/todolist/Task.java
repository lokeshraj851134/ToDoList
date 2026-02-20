package com.example.todolist;

public class Task {
    private String name;
    private String timestamp;
    private String priority;

    public Task(String name, String timestamp, String priority) {
        this.name = name;
        this.timestamp = timestamp;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getPriority() {
        return priority;
    }
}
