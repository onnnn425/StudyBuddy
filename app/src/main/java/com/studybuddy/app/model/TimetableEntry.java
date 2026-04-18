package com.studybuddy.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TimetableEntry")
public class TimetableEntry {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String subject;
    private String dayOfWeek;
    private String startTime;
    private String endTime;
    private String location;

    public TimetableEntry() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "TimetableEntry{id=" + id + ", subject='" + subject + "', dayOfWeek='" + dayOfWeek + "', startTime='" + startTime + "', endTime='" + endTime + "', location='" + location + "'}";
    }
}
