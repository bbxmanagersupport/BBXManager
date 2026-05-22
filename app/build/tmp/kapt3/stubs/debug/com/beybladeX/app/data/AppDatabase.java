package com.beybladeX.app.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\r"}, d2 = {"Lcom/beybladeX/app/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "beyPartDao", "Lcom/beybladeX/app/data/BeyPartDao;", "ownedPartDao", "Lcom/beybladeX/app/data/OwnedPartDao;", "beybladeDao", "Lcom/beybladeX/app/data/BeybladeDao;", "deckDao", "Lcom/beybladeX/app/data/DeckDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.beybladeX.app.data.BeyPart.class, com.beybladeX.app.data.OwnedPart.class, com.beybladeX.app.data.Beyblade.class, com.beybladeX.app.data.Deck.class}, version = 11, exportSchema = false)
@androidx.room.TypeConverters(value = {com.beybladeX.app.data.Converters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.beybladeX.app.data.AppDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_8_9 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_9_10 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_10_11 = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.beybladeX.app.data.AppDatabase.Companion Companion = null;
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.beybladeX.app.data.BeyPartDao beyPartDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.beybladeX.app.data.OwnedPartDao ownedPartDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.beybladeX.app.data.BeybladeDao beybladeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.beybladeX.app.data.DeckDao deckDao();
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/beybladeX/app/data/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/beybladeX/app/data/AppDatabase;", "MIGRATION_8_9", "Landroidx/room/migration/Migration;", "getMIGRATION_8_9", "()Landroidx/room/migration/Migration;", "MIGRATION_9_10", "getMIGRATION_9_10", "MIGRATION_10_11", "getMIGRATION_10_11", "getInstance", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_8_9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_9_10() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.room.migration.Migration getMIGRATION_10_11() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.beybladeX.app.data.AppDatabase getInstance(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}