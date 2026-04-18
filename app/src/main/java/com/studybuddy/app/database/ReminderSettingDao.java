package com.studybuddy.app.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.studybuddy.app.model.ReminderSetting;

import java.util.List;

@Dao
public interface ReminderSettingDao {

    @Insert
    long insert(ReminderSetting reminderSetting);

    @Update
    int update(ReminderSetting reminderSetting);

    @Delete
    int delete(ReminderSetting reminderSetting);

    @Query("SELECT * FROM ReminderSetting")
    List<ReminderSetting> getAll();

    @Query("SELECT * FROM ReminderSetting WHERE id = :id")
    ReminderSetting getById(int id);
}
