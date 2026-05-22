package com.beybladeX.app.data;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class DeckDao_Impl implements DeckDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Deck> __insertAdapterOfDeck;

  private final EntityDeleteOrUpdateAdapter<Deck> __deleteAdapterOfDeck;

  public DeckDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfDeck = new EntityInsertAdapter<Deck>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `my_decks` (`id`,`name`,`bey1Id`,`bey2Id`,`bey3Id`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Deck entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        statement.bindLong(3, entity.getBey1Id());
        statement.bindLong(4, entity.getBey2Id());
        statement.bindLong(5, entity.getBey3Id());
      }
    };
    this.__deleteAdapterOfDeck = new EntityDeleteOrUpdateAdapter<Deck>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `my_decks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Deck entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Deck deck, final Continuation<? super Long> $completion) {
    if (deck == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfDeck.insertAndReturnId(_connection, deck);
    }, $completion);
  }

  @Override
  public Object delete(final Deck deck, final Continuation<? super Unit> $completion) {
    if (deck == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfDeck.handle(_connection, deck);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Deck>> getAll() {
    final String _sql = "SELECT * FROM my_decks ORDER BY name";
    return FlowUtil.createFlow(__db, false, new String[] {"my_decks"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfBey1Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey1Id");
        final int _columnIndexOfBey2Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey2Id");
        final int _columnIndexOfBey3Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey3Id");
        final List<Deck> _result = new ArrayList<Deck>();
        while (_stmt.step()) {
          final Deck _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final long _tmpBey1Id;
          _tmpBey1Id = _stmt.getLong(_columnIndexOfBey1Id);
          final long _tmpBey2Id;
          _tmpBey2Id = _stmt.getLong(_columnIndexOfBey2Id);
          final long _tmpBey3Id;
          _tmpBey3Id = _stmt.getLong(_columnIndexOfBey3Id);
          _item = new Deck(_tmpId,_tmpName,_tmpBey1Id,_tmpBey2Id,_tmpBey3Id);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllOnce(final Continuation<? super List<Deck>> $completion) {
    final String _sql = "SELECT * FROM my_decks";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfBey1Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey1Id");
        final int _columnIndexOfBey2Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey2Id");
        final int _columnIndexOfBey3Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey3Id");
        final List<Deck> _result = new ArrayList<Deck>();
        while (_stmt.step()) {
          final Deck _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final long _tmpBey1Id;
          _tmpBey1Id = _stmt.getLong(_columnIndexOfBey1Id);
          final long _tmpBey2Id;
          _tmpBey2Id = _stmt.getLong(_columnIndexOfBey2Id);
          final long _tmpBey3Id;
          _tmpBey3Id = _stmt.getLong(_columnIndexOfBey3Id);
          _item = new Deck(_tmpId,_tmpName,_tmpBey1Id,_tmpBey2Id,_tmpBey3Id);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getById(final long id, final Continuation<? super Deck> $completion) {
    final String _sql = "SELECT * FROM my_decks WHERE id = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfBey1Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey1Id");
        final int _columnIndexOfBey2Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey2Id");
        final int _columnIndexOfBey3Id = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bey3Id");
        final Deck _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final long _tmpBey1Id;
          _tmpBey1Id = _stmt.getLong(_columnIndexOfBey1Id);
          final long _tmpBey2Id;
          _tmpBey2Id = _stmt.getLong(_columnIndexOfBey2Id);
          final long _tmpBey3Id;
          _tmpBey3Id = _stmt.getLong(_columnIndexOfBey3Id);
          _result = new Deck(_tmpId,_tmpName,_tmpBey1Id,_tmpBey2Id,_tmpBey3Id);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM my_decks";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
