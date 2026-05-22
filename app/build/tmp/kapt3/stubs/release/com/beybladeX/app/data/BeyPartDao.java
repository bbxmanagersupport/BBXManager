package com.beybladeX.app.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH\'J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0016\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0017\u00c0\u0006\u0003"}, d2 = {"Lcom/beybladeX/app/data/BeyPartDao;", "", "getAll", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/beybladeX/app/data/BeyPart;", "getByType", "type", "Lcom/beybladeX/app/data/PartType;", "getById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "", "parts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pruneUnowned", "keepIds", "deleteAll", "app_release"})
@androidx.room.Dao()
public abstract interface BeyPartDao {
    
    @androidx.room.Query(value = "SELECT * FROM catalog_parts ORDER BY type, name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.beybladeX.app.data.BeyPart>> getAll();
    
    @androidx.room.Query(value = "SELECT * FROM catalog_parts WHERE type = :type ORDER BY name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.beybladeX.app.data.BeyPart>> getByType(@org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.PartType type);
    
    @androidx.room.Query(value = "SELECT * FROM catalog_parts WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.beybladeX.app.data.BeyPart> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.BeyPart> parts, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM catalog_parts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object count(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    /**
     * Removes catalog entries that are no longer on the wiki and are not owned by the user.
     * Call AFTER insertAll() so owned parts are never wiped mid-sync.
     */
    @androidx.room.Query(value = "DELETE FROM catalog_parts WHERE id NOT IN (:keepIds) AND id NOT IN (SELECT partId FROM my_parts)")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object pruneUnowned(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> keepIds, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM catalog_parts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}