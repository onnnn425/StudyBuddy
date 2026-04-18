package com.studybuddy.app.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.studybuddy.app.model.TimetableEntry;

import java.util.List;

@Dao
public interface TimetableDao {

    @Insert
    long insert(TimetableEntry timetableEntry);

    @Update
    int update(TimetableEntry timetableEntry);

    @Delete
    int delete(TimetableEntry timetableEntry);

    @Query("SELECT * FROM TimetableEntry")
    List<TimetableEntry> getAll();

    @Query("SELECT * FROM TimetableEntry WHERE id = :id")
    TimetableEntry getById(int id);
}
