package com.beybladeX.app.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u00c6\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012\u00a8\u0006\u001e"}, d2 = {"Lcom/beybladeX/app/data/BackupFile;", "", "version", "", "exportedAt", "", "ownedParts", "", "Lcom/beybladeX/app/data/OwnedPartBackup;", "combos", "Lcom/beybladeX/app/data/ComboBackup;", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getVersion", "()I", "getExportedAt", "()Ljava/lang/String;", "getOwnedParts", "()Ljava/util/List;", "getCombos", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"})
public final class BackupFile {
    @com.google.gson.annotations.SerializedName(value = "version")
    private final int version = 0;
    @com.google.gson.annotations.SerializedName(value = "exported_at")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String exportedAt = null;
    @com.google.gson.annotations.SerializedName(value = "owned_parts")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.beybladeX.app.data.OwnedPartBackup> ownedParts = null;
    @com.google.gson.annotations.SerializedName(value = "combos")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.beybladeX.app.data.ComboBackup> combos = null;
    
    public BackupFile(int version, @org.jetbrains.annotations.NotNull()
    java.lang.String exportedAt, @org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.OwnedPartBackup> ownedParts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.ComboBackup> combos) {
        super();
    }
    
    public final int getVersion() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getExportedAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.beybladeX.app.data.OwnedPartBackup> getOwnedParts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.beybladeX.app.data.ComboBackup> getCombos() {
        return null;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.beybladeX.app.data.OwnedPartBackup> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.beybladeX.app.data.ComboBackup> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.beybladeX.app.data.BackupFile copy(int version, @org.jetbrains.annotations.NotNull()
    java.lang.String exportedAt, @org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.OwnedPartBackup> ownedParts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.ComboBackup> combos) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}