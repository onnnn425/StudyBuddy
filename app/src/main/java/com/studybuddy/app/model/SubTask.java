package com.studybuddy.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "SubTask")
public class SubTask {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int taskId;
    private String title;
    private boolean isCompleted;

    public SubTask() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "SubTask{id=" + id + ", taskId=" + taskId + ", title='" + title + "', isCompleted=" + isCompleted + "'}";
    }
}
