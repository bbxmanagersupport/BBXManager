package com.beybladeX.app.data;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile BeyPartDao _beyPartDao;

  private volatile OwnedPartDao _ownedPartDao;

  private volatile BeybladeDao _beybladeDao;

  private volatile DeckDao _deckDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(11, "f57307e013b109242b3dee1811097b15", "fea7406a51d1fcdcf4f2db96f7d19642") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `catalog_parts` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `spinDirection` TEXT NOT NULL, `attack` INTEGER NOT NULL, `defense` INTEGER NOT NULL, `stamina` INTEGER NOT NULL, `balance` INTEGER NOT NULL, `burstResistance` INTEGER NOT NULL, `weight` REAL NOT NULL, `system` TEXT NOT NULL, `description` TEXT NOT NULL, `imageUrl` TEXT, `aliases` TEXT, `releaseDateJp` TEXT, `availability` TEXT, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `my_parts` (`partId` TEXT NOT NULL, `quantity` INTEGER NOT NULL, PRIMARY KEY(`partId`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `my_beys` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `isCx` INTEGER NOT NULL, `bladeId` TEXT NOT NULL, `assistBladeId` TEXT, `overBladeId` TEXT, `lockChipId` TEXT, `ratchetId` TEXT, `bitId` TEXT, `totalAttack` INTEGER NOT NULL, `totalDefense` INTEGER NOT NULL, `totalStamina` INTEGER NOT NULL, `totalBalance` INTEGER NOT NULL, `totalBurstResistance` INTEGER NOT NULL, `totalWeight` REAL NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `my_decks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `bey1Id` INTEGER NOT NULL, `bey2Id` INTEGER NOT NULL, `bey3Id` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f57307e013b109242b3dee1811097b15')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `catalog_parts`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `my_parts`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `my_beys`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `my_decks`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsCatalogParts = new HashMap<String, TableInfo.Column>(16);
        _columnsCatalogParts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("spinDirection", new TableInfo.Column("spinDirection", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("attack", new TableInfo.Column("attack", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("defense", new TableInfo.Column("defense", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("stamina", new TableInfo.Column("stamina", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("balance", new TableInfo.Column("balance", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("burstResistance", new TableInfo.Column("burstResistance", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("weight", new TableInfo.Column("weight", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("system", new TableInfo.Column("system", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("aliases", new TableInfo.Column("aliases", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("releaseDateJp", new TableInfo.Column("releaseDateJp", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCatalogParts.put("availability", new TableInfo.Column("availability", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCatalogParts = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCatalogParts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCatalogParts = new TableInfo("catalog_parts", _columnsCatalogParts, _foreignKeysCatalogParts, _indicesCatalogParts);
        final TableInfo _existingCatalogParts = TableInfo.read(connection, "catalog_parts");
        if (!_infoCatalogParts.equals(_existingCatalogParts)) {
          return new RoomOpenDelegate.ValidationResult(false, "catalog_parts(com.beybladeX.app.data.BeyPart).\n"
                  + " Expected:\n" + _infoCatalogParts + "\n"
                  + " Found:\n" + _existingCatalogParts);
        }
        final Map<String, TableInfo.Column> _columnsMyParts = new HashMap<String, TableInfo.Column>(2);
        _columnsMyParts.put("partId", new TableInfo.Column("partId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyParts.put("quantity", new TableInfo.Column("quantity", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysMyParts = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesMyParts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMyParts = new TableInfo("my_parts", _columnsMyParts, _foreignKeysMyParts, _indicesMyParts);
        final TableInfo _existingMyParts = TableInfo.read(connection, "my_parts");
        if (!_infoMyParts.equals(_existingMyParts)) {
          return new RoomOpenDelegate.ValidationResult(false, "my_parts(com.beybladeX.app.data.OwnedPart).\n"
                  + " Expected:\n" + _infoMyParts + "\n"
                  + " Found:\n" + _existingMyParts);
        }
        final Map<String, TableInfo.Column> _columnsMyBeys = new HashMap<String, TableInfo.Column>(15);
        _columnsMyBeys.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("isCx", new TableInfo.Column("isCx", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("bladeId", new TableInfo.Column("bladeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("assistBladeId", new TableInfo.Column("assistBladeId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("overBladeId", new TableInfo.Column("overBladeId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("lockChipId", new TableInfo.Column("lockChipId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("ratchetId", new TableInfo.Column("ratchetId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("bitId", new TableInfo.Column("bitId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalAttack", new TableInfo.Column("totalAttack", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalDefense", new TableInfo.Column("totalDefense", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalStamina", new TableInfo.Column("totalStamina", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalBalance", new TableInfo.Column("totalBalance", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalBurstResistance", new TableInfo.Column("totalBurstResistance", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyBeys.put("totalWeight", new TableInfo.Column("totalWeight", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysMyBeys = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesMyBeys = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMyBeys = new TableInfo("my_beys", _columnsMyBeys, _foreignKeysMyBeys, _indicesMyBeys);
        final TableInfo _existingMyBeys = TableInfo.read(connection, "my_beys");
        if (!_infoMyBeys.equals(_existingMyBeys)) {
          return new RoomOpenDelegate.ValidationResult(false, "my_beys(com.beybladeX.app.data.Beyblade).\n"
                  + " Expected:\n" + _infoMyBeys + "\n"
                  + " Found:\n" + _existingMyBeys);
        }
        final Map<String, TableInfo.Column> _columnsMyDecks = new HashMap<String, TableInfo.Column>(5);
        _columnsMyDecks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyDecks.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyDecks.put("bey1Id", new TableInfo.Column("bey1Id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyDecks.put("bey2Id", new TableInfo.Column("bey2Id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMyDecks.put("bey3Id", new TableInfo.Column("bey3Id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysMyDecks = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesMyDecks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMyDecks = new TableInfo("my_decks", _columnsMyDecks, _foreignKeysMyDecks, _indicesMyDecks);
        final TableInfo _existingMyDecks = TableInfo.read(connection, "my_decks");
        if (!_infoMyDecks.equals(_existingMyDecks)) {
          return new RoomOpenDelegate.ValidationResult(false, "my_decks(com.beybladeX.app.data.Deck).\n"
                  + " Expected:\n" + _infoMyDecks + "\n"
                  + " Found:\n" + _existingMyDecks);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "catalog_parts", "my_parts", "my_beys", "my_decks");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "catalog_parts", "my_parts", "my_beys", "my_decks");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(BeyPartDao.class, BeyPartDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(OwnedPartDao.class, OwnedPartDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BeybladeDao.class, BeybladeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DeckDao.class, DeckDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public BeyPartDao beyPartDao() {
    if (_beyPartDao != null) {
      return _beyPartDao;
    } else {
      synchronized(this) {
        if(_beyPartDao == null) {
          _beyPartDao = new BeyPartDao_Impl(this);
        }
        return _beyPartDao;
      }
    }
  }

  @Override
  public OwnedPartDao ownedPartDao() {
    if (_ownedPartDao != null) {
      return _ownedPartDao;
    } else {
      synchronized(this) {
        if(_ownedPartDao == null) {
          _ownedPartDao = new OwnedPartDao_Impl(this);
        }
        return _ownedPartDao;
      }
    }
  }

  @Override
  public BeybladeDao beybladeDao() {
    if (_beybladeDao != null) {
      return _beybladeDao;
    } else {
      synchronized(this) {
        if(_beybladeDao == null) {
          _beybladeDao = new BeybladeDao_Impl(this);
        }
        return _beybladeDao;
      }
    }
  }

  @Override
  public DeckDao deckDao() {
    if (_deckDao != null) {
      return _deckDao;
    } else {
      synchronized(this) {
        if(_deckDao == null) {
          _deckDao = new DeckDao_Impl(this);
        }
        return _deckDao;
      }
    }
  }
}
