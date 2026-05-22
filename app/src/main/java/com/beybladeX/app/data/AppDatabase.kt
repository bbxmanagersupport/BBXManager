package com.beybladeX.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

class Converters {
    @TypeConverter fun fromPartType(v: PartType) = v.name
    @TypeConverter fun toPartType(v: String) = PartType.valueOf(v)
    @TypeConverter fun fromSpinDir(v: SpinDirection) = v.name
    @TypeConverter fun toSpinDir(v: String) = SpinDirection.valueOf(v)
}

@Database(
    entities = [BeyPart::class, OwnedPart::class, Beyblade::class, Deck::class],
    version = 11,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun beyPartDao(): BeyPartDao
    abstract fun ownedPartDao(): OwnedPartDao
    abstract fun beybladeDao(): BeybladeDao
    abstract fun deckDao(): DeckDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        val MIGRATION_8_9 = object : Migration(8, 9) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE catalog_parts ADD COLUMN aliases TEXT")
            }
        }

        val MIGRATION_9_10 = object : Migration(9, 10) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE catalog_parts ADD COLUMN releaseDateJp TEXT")
            }
        }

        val MIGRATION_10_11 = object : Migration(10, 11) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE catalog_parts ADD COLUMN availability TEXT")
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "beybladeX.db"
                ).addMigrations(MIGRATION_8_9, MIGRATION_9_10, MIGRATION_10_11)
                .fallbackToDestructiveMigration()
                .build().also { INSTANCE = it }
            }
    }
}
