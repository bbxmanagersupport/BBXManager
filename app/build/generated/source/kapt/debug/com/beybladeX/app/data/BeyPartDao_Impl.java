package com.beybladeX.app.data;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class BeyPartDao_Impl implements BeyPartDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<BeyPart> __insertAdapterOfBeyPart;

  private final Converters __converters = new Converters();

  public BeyPartDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfBeyPart = new EntityInsertAdapter<BeyPart>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `catalog_parts` (`id`,`name`,`type`,`spinDirection`,`attack`,`defense`,`stamina`,`balance`,`burstResistance`,`weight`,`system`,`description`,`imageUrl`,`aliases`,`releaseDateJp`,`availability`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final BeyPart entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        final String _tmp = __converters.fromPartType(entity.getType());
        if (_tmp == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, _tmp);
        }
        final String _tmp_1 = __converters.fromSpinDir(entity.getSpinDirection());
        if (_tmp_1 == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, _tmp_1);
        }
        statement.bindLong(5, entity.getAttack());
        statement.bindLong(6, entity.getDefense());
        statement.bindLong(7, entity.getStamina());
        statement.bindLong(8, entity.getBalance());
        statement.bindLong(9, entity.getBurstResistance());
        statement.bindDouble(10, entity.getWeight());
        if (entity.getSystem() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getSystem());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getDescription());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getImageUrl());
        }
        if (entity.getAliases() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getAliases());
        }
        if (entity.getReleaseDateJp() == null) {
          statement.bindNull(15);
        } else {
          statement.bindText(15, entity.getReleaseDateJp());
        }
        if (entity.getAvailability() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getAvailability());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<BeyPart> parts, final Continuation<? super Unit> $completion) {
    if (parts == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfBeyPart.insert(_connection, parts);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<BeyPart>> getAll() {
    final String _sql = "SELECT * FROM catalog_parts ORDER BY type, name";
    return FlowUtil.createFlow(__db, false, new String[] {"catalog_parts"}, (_connection) -> {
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
        final int _columnIndexOfAliases = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "aliases");
        final int _columnIndexOfReleaseDateJp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "releaseDateJp");
        final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
        final List<BeyPart> _result = new ArrayList<BeyPart>();
        while (_stmt.step()) {
          final BeyPart _item;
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
          final String _tmpAliases;
          if (_stmt.isNull(_columnIndexOfAliases)) {
            _tmpAliases = null;
          } else {
            _tmpAliases = _stmt.getText(_columnIndexOfAliases);
          }
          final String _tmpReleaseDateJp;
          if (_stmt.isNull(_columnIndexOfReleaseDateJp)) {
            _tmpReleaseDateJp = null;
          } else {
            _tmpReleaseDateJp = _stmt.getText(_columnIndexOfReleaseDateJp);
          }
          final String _tmpAvailability;
          if (_stmt.isNull(_columnIndexOfAvailability)) {
            _tmpAvailability = null;
          } else {
            _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
          }
          _item = new BeyPart(_tmpId,_tmpName,_tmpType,_tmpSpinDirection,_tmpAttack,_tmpDefense,_tmpStamina,_tmpBalance,_tmpBurstResistance,_tmpWeight,_tmpSystem,_tmpDescription,_tmpImageUrl,_tmpAliases,_tmpReleaseDateJp,_tmpAvailability);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<BeyPart>> getByType(final PartType type) {
    final String _sql = "SELECT * FROM catalog_parts WHERE type = ? ORDER BY name";
    return FlowUtil.createFlow(__db, false, new String[] {"catalog_parts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        final String _tmp = __converters.fromPartType(type);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, _tmp);
        }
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
        final int _columnIndexOfAliases = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "aliases");
        final int _columnIndexOfReleaseDateJp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "releaseDateJp");
        final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
        final List<BeyPart> _result = new ArrayList<BeyPart>();
        while (_stmt.step()) {
          final BeyPart _item;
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
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toPartType(_tmp_1);
          final SpinDirection _tmpSpinDirection;
          final String _tmp_2;
          if (_stmt.isNull(_columnIndexOfSpinDirection)) {
            _tmp_2 = null;
          } else {
            _tmp_2 = _stmt.getText(_columnIndexOfSpinDirection);
          }
          _tmpSpinDirection = __converters.toSpinDir(_tmp_2);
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
          final String _tmpAliases;
          if (_stmt.isNull(_columnIndexOfAliases)) {
            _tmpAliases = null;
          } else {
            _tmpAliases = _stmt.getText(_columnIndexOfAliases);
          }
          final String _tmpReleaseDateJp;
          if (_stmt.isNull(_columnIndexOfReleaseDateJp)) {
            _tmpReleaseDateJp = null;
          } else {
            _tmpReleaseDateJp = _stmt.getText(_columnIndexOfReleaseDateJp);
          }
          final String _tmpAvailability;
          if (_stmt.isNull(_columnIndexOfAvailability)) {
            _tmpAvailability = null;
          } else {
            _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
          }
          _item = new BeyPart(_tmpId,_tmpName,_tmpType,_tmpSpinDirection,_tmpAttack,_tmpDefense,_tmpStamina,_tmpBalance,_tmpBurstResistance,_tmpWeight,_tmpSystem,_tmpDescription,_tmpImageUrl,_tmpAliases,_tmpReleaseDateJp,_tmpAvailability);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getById(final String id, final Continuation<? super BeyPart> $completion) {
    final String _sql = "SELECT * FROM catalog_parts WHERE id = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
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
        final int _columnIndexOfAliases = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "aliases");
        final int _columnIndexOfReleaseDateJp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "releaseDateJp");
        final int _columnIndexOfAvailability = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "availability");
        final BeyPart _result;
        if (_stmt.step()) {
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
          final String _tmpAliases;
          if (_stmt.isNull(_columnIndexOfAliases)) {
            _tmpAliases = null;
          } else {
            _tmpAliases = _stmt.getText(_columnIndexOfAliases);
          }
          final String _tmpReleaseDateJp;
          if (_stmt.isNull(_columnIndexOfReleaseDateJp)) {
            _tmpReleaseDateJp = null;
          } else {
            _tmpReleaseDateJp = _stmt.getText(_columnIndexOfReleaseDateJp);
          }
          final String _tmpAvailability;
          if (_stmt.isNull(_columnIndexOfAvailability)) {
            _tmpAvailability = null;
          } else {
            _tmpAvailability = _stmt.getText(_columnIndexOfAvailability);
          }
          _result = new BeyPart(_tmpId,_tmpName,_tmpType,_tmpSpinDirection,_tmpAttack,_tmpDefense,_tmpStamina,_tmpBalance,_tmpBurstResistance,_tmpWeight,_tmpSystem,_tmpDescription,_tmpImageUrl,_tmpAliases,_tmpReleaseDateJp,_tmpAvailability);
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
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM catalog_parts";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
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
  public Object pruneUnowned(final List<String> keepIds,
      final Continuation<? super Unit> $completion) {
    final StringBuilder _stringBuilder = new StringBuilder();
    _stringBuilder.append("DELETE FROM catalog_parts WHERE id NOT IN (");
    final int _inputSize = keepIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(") AND id NOT IN (SELECT partId FROM my_parts)");
    final String _sql = _stringBuilder.toString();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        for (String _item : keepIds) {
          if (_item == null) {
            _stmt.bindNull(_argIndex);
          } else {
            _stmt.bindText(_argIndex, _item);
          }
          _argIndex++;
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM catalog_parts";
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
