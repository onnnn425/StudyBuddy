package com.studybuddy.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.studybuddy.app.model.CalendarEvent;
import com.studybuddy.app.model.Note;
import com.studybuddy.app.model.ReminderSetting;
import com.studybuddy.app.model.SubTask;
import com.studybuddy.app.model.Task;
import com.studybuddy.app.model.TimetableEntry;

@Database(
        entities = {
                Task.class,
                SubTask.class,
                Note.class,
                TimetableEntry.class,
                CalendarEvent.class,
                ReminderSetting.class
        },
        version = 1,
        exportSchema = false
)
public abstract class StudyBuddyDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "studybuddy_database";
    private static volatile StudyBuddyDatabase instance;

    public abstract TaskDao taskDao();

    public abstract SubTaskDao subTaskDao();

    public abstract NoteDao noteDao();

    public abstract TimetableDao timetableDao();

    public abstract CalendarEventDao calendarEventDao();

    public abstract ReminderSettingDao reminderSettingDao();

    public static StudyBuddyDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (StudyBuddyDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    StudyBuddyDatabase.class,
                                    DATABASE_NAME
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instance;
    }
}
