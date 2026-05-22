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
public final class BeybladeDao_Impl implements BeybladeDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Beyblade> __insertAdapterOfBeyblade;

  private final EntityDeleteOrUpdateAdapter<Beyblade> __deleteAdapterOfBeyblade;

  public BeybladeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfBeyblade = new EntityInsertAdapter<Beyblade>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `my_beys` (`id`,`name`,`isCx`,`bladeId`,`assistBladeId`,`overBladeId`,`lockChipId`,`ratchetId`,`bitId`,`totalAttack`,`totalDefense`,`totalStamina`,`totalBalance`,`totalBurstResistance`,`totalWeight`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Beyblade entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        final int _tmp = entity.isCx() ? 1 : 0;
        statement.bindLong(3, _tmp);
        if (entity.getBladeId() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getBladeId());
        }
        if (entity.getAssistBladeId() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getAssistBladeId());
        }
        if (entity.getOverBladeId() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getOverBladeId());
        }
        if (entity.getLockChipId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getLockChipId());
        }
        if (entity.getRatchetId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getRatchetId());
        }
        if (entity.getBitId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getBitId());
        }
        statement.bindLong(10, entity.getTotalAttack());
        statement.bindLong(11, entity.getTotalDefense());
        statement.bindLong(12, entity.getTotalStamina());
        statement.bindLong(13, entity.getTotalBalance());
        statement.bindLong(14, entity.getTotalBurstResistance());
        statement.bindDouble(15, entity.getTotalWeight());
      }
    };
    this.__deleteAdapterOfBeyblade = new EntityDeleteOrUpdateAdapter<Beyblade>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `my_beys` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Beyblade entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Beyblade bey, final Continuation<? super Long> $completion) {
    if (bey == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfBeyblade.insertAndReturnId(_connection, bey);
    }, $completion);
  }

  @Override
  public Object insertAll(final List<Beyblade> beys, final Continuation<? super Unit> $completion) {
    if (beys == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfBeyblade.insert(_connection, beys);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object delete(final Beyblade bey, final Continuation<? super Unit> $completion) {
    if (bey == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfBeyblade.handle(_connection, bey);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Beyblade>> getAll() {
    final String _sql = "SELECT * FROM my_beys ORDER BY name";
    return FlowUtil.createFlow(__db, false, new String[] {"my_beys"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIsCx = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCx");
        final int _columnIndexOfBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bladeId");
        final int _columnIndexOfAssistBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "assistBladeId");
        final int _columnIndexOfOverBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "overBladeId");
        final int _columnIndexOfLockChipId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lockChipId");
        final int _columnIndexOfRatchetId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ratchetId");
        final int _columnIndexOfBitId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bitId");
        final int _columnIndexOfTotalAttack = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalAttack");
        final int _columnIndexOfTotalDefense = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalDefense");
        final int _columnIndexOfTotalStamina = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalStamina");
        final int _columnIndexOfTotalBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBalance");
        final int _columnIndexOfTotalBurstResistance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBurstResistance");
        final int _columnIndexOfTotalWeight = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalWeight");
        final List<Beyblade> _result = new ArrayList<Beyblade>();
        while (_stmt.step()) {
          final Beyblade _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final boolean _tmpIsCx;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCx));
          _tmpIsCx = _tmp != 0;
          final String _tmpBladeId;
          if (_stmt.isNull(_columnIndexOfBladeId)) {
            _tmpBladeId = null;
          } else {
            _tmpBladeId = _stmt.getText(_columnIndexOfBladeId);
          }
          final String _tmpAssistBladeId;
          if (_stmt.isNull(_columnIndexOfAssistBladeId)) {
            _tmpAssistBladeId = null;
          } else {
            _tmpAssistBladeId = _stmt.getText(_columnIndexOfAssistBladeId);
          }
          final String _tmpOverBladeId;
          if (_stmt.isNull(_columnIndexOfOverBladeId)) {
            _tmpOverBladeId = null;
          } else {
            _tmpOverBladeId = _stmt.getText(_columnIndexOfOverBladeId);
          }
          final String _tmpLockChipId;
          if (_stmt.isNull(_columnIndexOfLockChipId)) {
            _tmpLockChipId = null;
          } else {
            _tmpLockChipId = _stmt.getText(_columnIndexOfLockChipId);
          }
          final String _tmpRatchetId;
          if (_stmt.isNull(_columnIndexOfRatchetId)) {
            _tmpRatchetId = null;
          } else {
            _tmpRatchetId = _stmt.getText(_columnIndexOfRatchetId);
          }
          final String _tmpBitId;
          if (_stmt.isNull(_columnIndexOfBitId)) {
            _tmpBitId = null;
          } else {
            _tmpBitId = _stmt.getText(_columnIndexOfBitId);
          }
          final int _tmpTotalAttack;
          _tmpTotalAttack = (int) (_stmt.getLong(_columnIndexOfTotalAttack));
          final int _tmpTotalDefense;
          _tmpTotalDefense = (int) (_stmt.getLong(_columnIndexOfTotalDefense));
          final int _tmpTotalStamina;
          _tmpTotalStamina = (int) (_stmt.getLong(_columnIndexOfTotalStamina));
          final int _tmpTotalBalance;
          _tmpTotalBalance = (int) (_stmt.getLong(_columnIndexOfTotalBalance));
          final int _tmpTotalBurstResistance;
          _tmpTotalBurstResistance = (int) (_stmt.getLong(_columnIndexOfTotalBurstResistance));
          final float _tmpTotalWeight;
          _tmpTotalWeight = (float) (_stmt.getDouble(_columnIndexOfTotalWeight));
          _item = new Beyblade(_tmpId,_tmpName,_tmpIsCx,_tmpBladeId,_tmpAssistBladeId,_tmpOverBladeId,_tmpLockChipId,_tmpRatchetId,_tmpBitId,_tmpTotalAttack,_tmpTotalDefense,_tmpTotalStamina,_tmpTotalBalance,_tmpTotalBurstResistance,_tmpTotalWeight);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getById(final long id, final Continuation<? super Beyblade> $completion) {
    final String _sql = "SELECT * FROM my_beys WHERE id = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIsCx = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCx");
        final int _columnIndexOfBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bladeId");
        final int _columnIndexOfAssistBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "assistBladeId");
        final int _columnIndexOfOverBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "overBladeId");
        final int _columnIndexOfLockChipId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lockChipId");
        final int _columnIndexOfRatchetId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ratchetId");
        final int _columnIndexOfBitId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bitId");
        final int _columnIndexOfTotalAttack = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalAttack");
        final int _columnIndexOfTotalDefense = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalDefense");
        final int _columnIndexOfTotalStamina = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalStamina");
        final int _columnIndexOfTotalBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBalance");
        final int _columnIndexOfTotalBurstResistance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBurstResistance");
        final int _columnIndexOfTotalWeight = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalWeight");
        final Beyblade _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final boolean _tmpIsCx;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCx));
          _tmpIsCx = _tmp != 0;
          final String _tmpBladeId;
          if (_stmt.isNull(_columnIndexOfBladeId)) {
            _tmpBladeId = null;
          } else {
            _tmpBladeId = _stmt.getText(_columnIndexOfBladeId);
          }
          final String _tmpAssistBladeId;
          if (_stmt.isNull(_columnIndexOfAssistBladeId)) {
            _tmpAssistBladeId = null;
          } else {
            _tmpAssistBladeId = _stmt.getText(_columnIndexOfAssistBladeId);
          }
          final String _tmpOverBladeId;
          if (_stmt.isNull(_columnIndexOfOverBladeId)) {
            _tmpOverBladeId = null;
          } else {
            _tmpOverBladeId = _stmt.getText(_columnIndexOfOverBladeId);
          }
          final String _tmpLockChipId;
          if (_stmt.isNull(_columnIndexOfLockChipId)) {
            _tmpLockChipId = null;
          } else {
            _tmpLockChipId = _stmt.getText(_columnIndexOfLockChipId);
          }
          final String _tmpRatchetId;
          if (_stmt.isNull(_columnIndexOfRatchetId)) {
            _tmpRatchetId = null;
          } else {
            _tmpRatchetId = _stmt.getText(_columnIndexOfRatchetId);
          }
          final String _tmpBitId;
          if (_stmt.isNull(_columnIndexOfBitId)) {
            _tmpBitId = null;
          } else {
            _tmpBitId = _stmt.getText(_columnIndexOfBitId);
          }
          final int _tmpTotalAttack;
          _tmpTotalAttack = (int) (_stmt.getLong(_columnIndexOfTotalAttack));
          final int _tmpTotalDefense;
          _tmpTotalDefense = (int) (_stmt.getLong(_columnIndexOfTotalDefense));
          final int _tmpTotalStamina;
          _tmpTotalStamina = (int) (_stmt.getLong(_columnIndexOfTotalStamina));
          final int _tmpTotalBalance;
          _tmpTotalBalance = (int) (_stmt.getLong(_columnIndexOfTotalBalance));
          final int _tmpTotalBurstResistance;
          _tmpTotalBurstResistance = (int) (_stmt.getLong(_columnIndexOfTotalBurstResistance));
          final float _tmpTotalWeight;
          _tmpTotalWeight = (float) (_stmt.getDouble(_columnIndexOfTotalWeight));
          _result = new Beyblade(_tmpId,_tmpName,_tmpIsCx,_tmpBladeId,_tmpAssistBladeId,_tmpOverBladeId,_tmpLockChipId,_tmpRatchetId,_tmpBitId,_tmpTotalAttack,_tmpTotalDefense,_tmpTotalStamina,_tmpTotalBalance,_tmpTotalBurstResistance,_tmpTotalWeight);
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
  public Object getAllOnce(final Continuation<? super List<Beyblade>> $completion) {
    final String _sql = "SELECT * FROM my_beys ORDER BY name";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIsCx = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCx");
        final int _columnIndexOfBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bladeId");
        final int _columnIndexOfAssistBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "assistBladeId");
        final int _columnIndexOfOverBladeId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "overBladeId");
        final int _columnIndexOfLockChipId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lockChipId");
        final int _columnIndexOfRatchetId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ratchetId");
        final int _columnIndexOfBitId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "bitId");
        final int _columnIndexOfTotalAttack = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalAttack");
        final int _columnIndexOfTotalDefense = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalDefense");
        final int _columnIndexOfTotalStamina = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalStamina");
        final int _columnIndexOfTotalBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBalance");
        final int _columnIndexOfTotalBurstResistance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalBurstResistance");
        final int _columnIndexOfTotalWeight = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalWeight");
        final List<Beyblade> _result = new ArrayList<Beyblade>();
        while (_stmt.step()) {
          final Beyblade _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final boolean _tmpIsCx;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCx));
          _tmpIsCx = _tmp != 0;
          final String _tmpBladeId;
          if (_stmt.isNull(_columnIndexOfBladeId)) {
            _tmpBladeId = null;
          } else {
            _tmpBladeId = _stmt.getText(_columnIndexOfBladeId);
          }
          final String _tmpAssistBladeId;
          if (_stmt.isNull(_columnIndexOfAssistBladeId)) {
            _tmpAssistBladeId = null;
          } else {
            _tmpAssistBladeId = _stmt.getText(_columnIndexOfAssistBladeId);
          }
          final String _tmpOverBladeId;
          if (_stmt.isNull(_columnIndexOfOverBladeId)) {
            _tmpOverBladeId = null;
          } else {
            _tmpOverBladeId = _stmt.getText(_columnIndexOfOverBladeId);
          }
          final String _tmpLockChipId;
          if (_stmt.isNull(_columnIndexOfLockChipId)) {
            _tmpLockChipId = null;
          } else {
            _tmpLockChipId = _stmt.getText(_columnIndexOfLockChipId);
          }
          final String _tmpRatchetId;
          if (_stmt.isNull(_columnIndexOfRatchetId)) {
            _tmpRatchetId = null;
          } else {
            _tmpRatchetId = _stmt.getText(_columnIndexOfRatchetId);
          }
          final String _tmpBitId;
          if (_stmt.isNull(_columnIndexOfBitId)) {
            _tmpBitId = null;
          } else {
            _tmpBitId = _stmt.getText(_columnIndexOfBitId);
          }
          final int _tmpTotalAttack;
          _tmpTotalAttack = (int) (_stmt.getLong(_columnIndexOfTotalAttack));
          final int _tmpTotalDefense;
          _tmpTotalDefense = (int) (_stmt.getLong(_columnIndexOfTotalDefense));
          final int _tmpTotalStamina;
          _tmpTotalStamina = (int) (_stmt.getLong(_columnIndexOfTotalStamina));
          final int _tmpTotalBalance;
          _tmpTotalBalance = (int) (_stmt.getLong(_columnIndexOfTotalBalance));
          final int _tmpTotalBurstResistance;
          _tmpTotalBurstResistance = (int) (_stmt.getLong(_columnIndexOfTotalBurstResistance));
          final float _tmpTotalWeight;
          _tmpTotalWeight = (float) (_stmt.getDouble(_columnIndexOfTotalWeight));
          _item = new Beyblade(_tmpId,_tmpName,_tmpIsCx,_tmpBladeId,_tmpAssistBladeId,_tmpOverBladeId,_tmpLockChipId,_tmpRatchetId,_tmpBitId,_tmpTotalAttack,_tmpTotalDefense,_tmpTotalStamina,_tmpTotalBalance,_tmpTotalBurstResistance,_tmpTotalWeight);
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
    final String _sql = "DELETE FROM my_beys";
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
