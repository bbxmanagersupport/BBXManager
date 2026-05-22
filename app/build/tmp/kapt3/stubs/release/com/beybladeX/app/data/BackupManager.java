package com.beybladeX.app.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0004\b\u0018\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/beybladeX/app/data/BackupManager;", "", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "db", "Lcom/beybladeX/app/data/AppDatabase;", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/Gson;", "suggestFilename", "", "exportBackup", "Lkotlin/Result;", "", "uri", "Landroid/net/Uri;", "exportBackup-gIAlu-s", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importBackup", "Lcom/beybladeX/app/data/ImportResult;", "importBackup-gIAlu-s", "app_release"})
public final class BackupManager {
    @org.jetbrains.annotations.NotNull()
    private final com.beybladeX.app.data.AppDatabase db = null;
    private final android.content.ContentResolver resolver = null;
    private final com.google.gson.Gson gson = null;
    
    public BackupManager(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super();
    }
    
    /**
     * Suggested filename for the export dialog, e.g. bbx_backup_2026-05-22.json
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String suggestFilename() {
        return null;
    }
}