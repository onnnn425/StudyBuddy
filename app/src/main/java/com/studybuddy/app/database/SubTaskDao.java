package com.studybuddy.app.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.studybuddy.app.model.SubTask;

import java.util.List;

@Dao
public interface SubTaskDao {

    @Insert
    long insert(SubTask subTask);

    @Update
    int update(SubTask subTask);

    @Delete
    int delete(SubTask subTask);

    @Query("SELECT * FROM SubTask")
    List<SubTask> getAll();

    @Query("SELECT * FROM SubTask WHERE id = :id")
    SubTask getById(int id);
}
