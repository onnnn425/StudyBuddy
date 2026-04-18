package com.studybuddy.app.database;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.studybuddy.app.model.ReminderSetting;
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
public final class ReminderSettingDao_Impl implements ReminderSettingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ReminderSetting> __insertionAdapterOfReminderSetting;

  private final EntityDeletionOrUpdateAdapter<ReminderSetting> __deletionAdapterOfReminderSetting;

  private final EntityDeletionOrUpdateAdapter<ReminderSetting> __updateAdapterOfReminderSetting;

  public ReminderSettingDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReminderSetting = new EntityInsertionAdapter<ReminderSetting>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR ABORT INTO `ReminderSetting` (`id`,`eventId`,`reminderTime`,`isEnabled`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ReminderSetting value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getEventId());
        if (value.getReminderTime() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getReminderTime());
        }
        final int _tmp = value.isEnabled() ? 1 : 0;
        stmt.bindLong(4, _tmp);
      }
    };
    this.__deletionAdapterOfReminderSetting = new EntityDeletionOrUpdateAdapter<ReminderSetting>(__db) {
      @Override
      public String createQuery() {
        return "DELETE FROM `ReminderSetting` WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ReminderSetting value) {
        stmt.bindLong(1, value.getId());
      }
    };
    this.__updateAdapterOfReminderSetting = new EntityDeletionOrUpdateAdapter<ReminderSetting>(__db) {
      @Override
      public String createQuery() {
        return "UPDATE OR ABORT `ReminderSetting` SET `id` = ?,`eventId` = ?,`reminderTime` = ?,`isEnabled` = ? WHERE `id` = ?";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, ReminderSetting value) {
        stmt.bindLong(1, value.getId());
        stmt.bindLong(2, value.getEventId());
        if (value.getReminderTime() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getReminderTime());
        }
        final int _tmp = value.isEnabled() ? 1 : 0;
        stmt.bindLong(4, _tmp);
        stmt.bindLong(5, value.getId());
      }
    };
  }

  @Override
  public long insert(final ReminderSetting reminderSetting) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      long _result = __insertionAdapterOfReminderSetting.insertAndReturnId(reminderSetting);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final ReminderSetting reminderSetting) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total +=__deletionAdapterOfReminderSetting.handle(reminderSetting);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int update(final ReminderSetting reminderSetting) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total +=__updateAdapterOfReminderSetting.handle(reminderSetting);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<ReminderSetting> getAll() {
    final String _sql = "SELECT * FROM ReminderSetting";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfEventId = CursorUtil.getColumnIndexOrThrow(_cursor, "eventId");
      final int _cursorIndexOfReminderTime = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderTime");
      final int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "isEnabled");
      final List<ReminderSetting> _result = new ArrayList<ReminderSetting>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final ReminderSetting _item;
        _item = new ReminderSetting();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final int _tmpEventId;
        _tmpEventId = _cursor.getInt(_cursorIndexOfEventId);
        _item.setEventId(_tmpEventId);
        final String _tmpReminderTime;
        if (_cursor.isNull(_cursorIndexOfReminderTime)) {
          _tmpReminderTime = null;
        } else {
          _tmpReminderTime = _cursor.getString(_cursorIndexOfReminderTime);
        }
        _item.setReminderTime(_tmpReminderTime);
        final boolean _tmpIsEnabled;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsEnabled);
        _tmpIsEnabled = _tmp != 0;
        _item.setEnabled(_tmpIsEnabled);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public ReminderSetting getById(final int id) {
    final String _sql = "SELECT * FROM ReminderSetting WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfEventId = CursorUtil.getColumnIndexOrThrow(_cursor, "eventId");
      final int _cursorIndexOfReminderTime = CursorUtil.getColumnIndexOrThrow(_cursor, "reminderTime");
      final int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "isEnabled");
      final ReminderSetting _result;
      if(_cursor.moveToFirst()) {
        _result = new ReminderSetting();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final int _tmpEventId;
        _tmpEventId = _cursor.getInt(_cursorIndexOfEventId);
        _result.setEventId(_tmpEventId);
        final String _tmpReminderTime;
        if (_cursor.isNull(_cursorIndexOfReminderTime)) {
          _tmpReminderTime = null;
        } else {
          _tmpReminderTime = _cursor.getString(_cursorIndexOfReminderTime);
        }
        _result.setReminderTime(_tmpReminderTime);
        final boolean _tmpIsEnabled;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsEnabled);
        _tmpIsEnabled = _tmp != 0;
        _result.setEnabled(_tmpIsEnabled);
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
