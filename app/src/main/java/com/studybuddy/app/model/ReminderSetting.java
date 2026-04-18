package com.studybuddy.app.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "ReminderSetting")
public class ReminderSetting {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int eventId;
    private String reminderTime;
    private boolean isEnabled;

    public ReminderSetting() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    @Override
    public String toString() {
        return "ReminderSetting{id=" + id + ", eventId=" + eventId + ", reminderTime='" + reminderTime + "', isEnabled=" + isEnabled + "'}";
    }
}
