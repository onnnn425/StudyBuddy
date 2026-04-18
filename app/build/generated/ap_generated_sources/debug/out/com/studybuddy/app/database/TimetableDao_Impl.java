package com.studybuddy.app.database;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.studybuddy.app.model.TimetableEntry;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TimetableDao_Impl implements TimetableDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TimetableEntry> __insertionAdapterOfTimetableEntry;

  private final EntityDeletionOrUpdateAdapter<TimetableEntry> __deletionAdapterOfTimetableEntry;

  private final EntityDeletionOrUpdateAdapter<TimetableEntry> __updateAdapterOfTimetableEntry;

  public TimetableDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTimetableEntry = new EntityInsertionAdapter<TimetableEntry>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `TimetableEntry` (`id`,`subject`,`dayOfWeek`,`startTime`,`endTime`,`location`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TimetableEntry value) {
        stmt.bindLong(1, value.getId());
        if (value.getSubject() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getSubject());
        }
        if (value.getDayOfWeek() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDayOfWeek());
        }
        if (value.getStartTime() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getStartTime());
        }
        if (value.getEndTime() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEndTime());
        }
        if (value.getLocation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getLocation());
        }
      }
    };
    this.__deletionAdapterOfTimetableEntry = new EntityDeletionOrUpdateAdapter<TimetableEntry>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `TimetableEntry` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TimetableEntry value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfTimetableEntry = new EntityDeletionOrUpdateAdapter<TimetableEntry>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `TimetableEntry` SET `id` = ?,`subject` = ?,`dayOfWeek` = ?,`startTime` = ?,`endTime` = ?,`location` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, TimetableEntry value) {
        stmt.bindLong(1, value.getId());
        if (value.getSubject() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getSubject());
        }
        if (value.getDayOfWeek() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getDayOfWeek());
        }
        if (value.getStartTime() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getStartTime());
        }
        if (value.getEndTime() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getEndTime());
        }
        if (value.getLocation() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getLocation());
        }
        stmt.bindLong(7, value.getId());
      }
    };
  }

  @Override
  public long insert(final TimetableEntry timetableEntry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfTimetableEntry.insertAndReturnId(timetableEntry);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final TimetableEntry timetableEntry) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total +=__deletionAdapterOfTimetableEntry.handle(timetableEntry);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int update(final TimetableEntry timetableEntry) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total +=__updateAdapterOfTimetableEntry.handle(timetableEntry);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<TimetableEntry> getAll() {
    final String _sql = "SELECT * FROM TimetableEntry";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
      final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
      final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
      final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
      final List<TimetableEntry> _result = new ArrayList<TimetableEntry>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final TimetableEntry _item;
        _item = new TimetableEntry();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        _item.setSubject(_tmpSubject);
        final String _tmpDayOfWeek;
        if (_cursor.isNull(_cursorIndexOfDayOfWeek)) {
          _tmpDayOfWeek = null;
        } else {
          _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek);
        }
        _item.setDayOfWeek(_tmpDayOfWeek);
        final String _tmpStartTime;
        if (_cursor.isNull(_cursorIndexOfStartTime)) {
          _tmpStartTime = null;
        } else {
          _tmpStartTime = _cursor.getString(_cursorIndexOfStartTime);
        }
        _item.setStartTime(_tmpStartTime);
        final String _tmpEndTime;
        if (_cursor.isNull(_cursorIndexOfEndTime)) {
          _tmpEndTime = null;
        } else {
          _tmpEndTime = _cursor.getString(_cursorIndexOfEndTime);
        }
        _item.setEndTime(_tmpEndTime);
        final String _tmpLocation;
        if (_cursor.isNull(_cursorIndexOfLocation)) {
          _tmpLocation = null;
        } else {
          _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
        }
        _item.setLocation(_tmpLocation);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public TimetableEntry getById(final int id) {
    final String _sql = "SELECT * FROM TimetableEntry WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
      final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
      final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
      final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
      final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
      final TimetableEntry _result;
      if(_cursor.moveToFirst()) {
        _result = new TimetableEntry();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpSubject;
        if (_cursor.isNull(_cursorIndexOfSubject)) {
          _tmpSubject = null;
        } else {
          _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
        }
        _result.setSubject(_tmpSubject);
        final String _tmpDayOfWeek;
        if (_cursor.isNull(_cursorIndexOfDayOfWeek)) {
          _tmpDayOfWeek = null;
        } else {
          _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek);
        }
        _result.setDayOfWeek(_tmpDayOfWeek);
        final String _tmpStartTime;
        if (_cursor.isNull(_cursorIndexOfStartTime)) {
          _tmpStartTime = null;
        } else {
          _tmpStartTime = _cursor.getString(_cursorIndexOfStartTime);
        }
        _result.setStartTime(_tmpStartTime);
        final String _tmpEndTime;
        if (_cursor.isNull(_cursorIndexOfEndTime)) {
          _tmpEndTime = null;
        } else {
          _tmpEndTime = _cursor.getString(_cursorIndexOfEndTime);
        }
        _result.setEndTime(_tmpEndTime);
        final String _tmpLocation;
        if (_cursor.isNull(_cursorIndexOfLocation)) {
          _tmpLocation = null;
        } else {
          _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
        }
        _result.setLocation(_tmpLocation);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
