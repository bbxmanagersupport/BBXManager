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
public final class OwnedPartDao_Impl implements OwnedPartDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<OwnedPart> __insertAdapterOfOwnedPart;

  private final EntityDeleteOrUpdateAdapter<OwnedPart> __deleteAdapterOfOwnedPart;

  private final Converters __converters = new Converters();

  public OwnedPartDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfOwnedPart = new EntityInsertAdapter<OwnedPart>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `my_parts` (`partId`,`quantity`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final OwnedPart entity) {
        if (entity.getPartId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getPartId());
        }
        statement.bindLong(2, entity.getQuantity());
      }
    };
    this.__deleteAdapterOfOwnedPart = new EntityDeleteOrUpdateAdapter<OwnedPart>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `my_parts` WHERE `partId` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final OwnedPart entity) {
        if (entity.getPartId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getPartId());
        }
      }
    };
  }

  @Override
  public Object upsert(final OwnedPart owned, final Continuation<? super Unit> $completion) {
    if (owned == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfOwnedPart.insert(_connection, owned);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertAll(final List<OwnedPart> parts,
      final Continuation<? super Unit> $completion) {
    if (parts == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfOwnedPart.insert(_connection, parts);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object delete(final OwnedPart owned, final Continuation<? super Unit> $completion) {
    if (owned == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfOwnedPart.handle(_connection, owned);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<OwnedPartDetail>> getOwnedWithDetails() {
    final String _sql = "SELECT `id`, `name`, `type`, `spinDirection`, `attack`, `defense`, `stamina`, `balance`, `burstResistance`, `weight`, `system`, `description`, `imageUrl`, `quantity` FROM (\n"
            + "        SELECT c.*, o.quantity \n"
            + "        FROM catalog_parts c \n"
            + "        INNER JOIN my_parts o ON c.id = o.partId\n"
            + "    )";
    return FlowUtil.createFlow(__db, false, new String[] {"catalog_parts",
        "my_parts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfSpinDirection = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "spinDirection");
        final int _columnIndexOfAttack = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "attack");
        final int _columnIndexOfDefense = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "defense");
        final int _columnIndexOfStamina = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stamina");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfBurstResistance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "burstResistance");
        final int _columnIndexOfWeight = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "weight");
        final int _columnIndexOfSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "system");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
        final int _columnIndexOfQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "quantity");
        final List<OwnedPartDetail> _result = new ArrayList<OwnedPartDetail>();
        while (_stmt.step()) {
          final OwnedPartDetail _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final PartType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toPartType(_tmp);
          final SpinDirection _tmpSpinDirection;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSpinDirection)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSpinDirection);
          }
          _tmpSpinDirection = __converters.toSpinDir(_tmp_1);
          final int _tmpAttack;
          _tmpAttack = (int) (_stmt.getLong(_columnIndexOfAttack));
          final int _tmpDefense;
          _tmpDefense = (int) (_stmt.getLong(_columnIndexOfDefense));
          final int _tmpStamina;
          _tmpStamina = (int) (_stmt.getLong(_columnIndexOfStamina));
          final int _tmpBalance;
          _tmpBalance = (int) (_stmt.getLong(_columnIndexOfBalance));
          final int _tmpBurstResistance;
          _tmpBurstResistance = (int) (_stmt.getLong(_columnIndexOfBurstResistance));
          final float _tmpWeight;
          _tmpWeight = (float) (_stmt.getDouble(_columnIndexOfWeight));
          final String _tmpSystem;
          if (_stmt.isNull(_columnIndexOfSystem)) {
            _tmpSystem = null;
          } else {
            _tmpSystem = _stmt.getText(_columnIndexOfSystem);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpImageUrl;
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null;
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
          }
          final int _tmpQuantity;
          _tmpQuantity = (int) (_stmt.getLong(_columnIndexOfQuantity));
          _item = new OwnedPartDetail(_tmpId,_tmpName,_tmpType,_tmpSpinDirection,_tmpAttack,_tmpDefense,_tmpStamina,_tmpBalance,_tmpBurstResistance,_tmpWeight,_tmpSystem,_tmpDescription,_tmpImageUrl,_tmpQuantity);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getOwned(final String partId, final Continuation<? super OwnedPart> $completion) {
    final String _sql = "SELECT * FROM my_parts WHERE partId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (partId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, partId);
        }
        final int _columnIndexOfPartId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "partId");
        final int _columnIndexOfQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "quantity");
        final OwnedPart _result;
        if (_stmt.step()) {
          final String _tmpPartId;
          if (_stmt.isNull(_columnIndexOfPartId)) {
            _tmpPartId = null;
          } else {
            _tmpPartId = _stmt.getText(_columnIndexOfPartId);
          }
          final int _tmpQuantity;
          _tmpQuantity = (int) (_stmt.getLong(_columnIndexOfQuantity));
          _result = new OwnedPart(_tmpPartId,_tmpQuantity);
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
  public Flow<List<String>> getOwnedIds() {
    final String _sql = "SELECT partId FROM my_parts";
    return FlowUtil.createFlow(__db, false, new String[] {"my_parts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final List<String> _result = new ArrayList<String>();
        while (_stmt.step()) {
          final String _item;
          if (_stmt.isNull(0)) {
            _item = null;
          } else {
            _item = _stmt.getText(0);
          }
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllOnce(final Continuation<? super List<OwnedPart>> $completion) {
    final String _sql = "SELECT * FROM my_parts";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfPartId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "partId");
        final int _columnIndexOfQuantity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "quantity");
        final List<OwnedPart> _result = new ArrayList<OwnedPart>();
        while (_stmt.step()) {
          final OwnedPart _item;
          final String _tmpPartId;
          if (_stmt.isNull(_columnIndexOfPartId)) {
            _tmpPartId = null;
          } else {
            _tmpPartId = _stmt.getText(_columnIndexOfPartId);
          }
          final int _tmpQuantity;
          _tmpQuantity = (int) (_stmt.getLong(_columnIndexOfQuantity));
          _item = new OwnedPart(_tmpPartId,_tmpQuantity);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM my_parts";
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
