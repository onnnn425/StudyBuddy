package com.studybuddy.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "CalendarEvent")
public class CalendarEvent {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String description;
    private String date;
    private String time;
    private String eventType;

    public CalendarEvent() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    @Override
    public String toString() {
        return "CalendarEvent{id=" + id + ", title='" + title + "', description='" + description + "', date='" + date + "', time='" + time + "', eventType='" + eventType + "'}";
    }
}
