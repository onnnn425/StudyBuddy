package com.studybuddy.app.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.studybuddy.app.model.CalendarEvent;

import java.util.List;

@Dao
public interface CalendarEventDao {

    @Insert
    long insert(CalendarEvent calendarEvent);

    @Update
    int update(CalendarEvent calendarEvent);

    @Delete
    int delete(CalendarEvent calendarEvent);

    @Query("SELECT * FROM CalendarEvent")
    List<CalendarEvent> getAll();

    @Query("SELECT * FROM CalendarEvent WHERE id = :id")
    CalendarEvent getById(int id);
}
