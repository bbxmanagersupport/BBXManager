package com.beybladeX.app.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003H\'J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0017\u00c0\u0006\u0003"}, d2 = {"Lcom/beybladeX/app/data/OwnedPartDao;", "", "getOwnedWithDetails", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/beybladeX/app/data/OwnedPartDetail;", "getOwned", "Lcom/beybladeX/app/data/OwnedPart;", "partId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsert", "", "owned", "(Lcom/beybladeX/app/data/OwnedPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "getOwnedIds", "getAllOnce", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "parts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "app_release"})
@androidx.room.Dao()
public abstract interface OwnedPartDao {
    
    @androidx.room.RewriteQueriesToDropUnusedColumns()
    @androidx.room.Query(value = "\n        SELECT c.*, o.quantity \n        FROM catalog_parts c \n        INNER JOIN my_parts o ON c.id = o.partId\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.beybladeX.app.data.OwnedPartDetail>> getOwnedWithDetails();
    
    @androidx.room.Query(value = "SELECT * FROM my_parts WHERE partId = :partId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOwned(@org.jetbrains.annotations.NotNull()
    java.lang.String partId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.beybladeX.app.data.OwnedPart> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsert(@org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.OwnedPart owned, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.beybladeX.app.data.OwnedPart owned, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT partId FROM my_parts")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> getOwnedIds();
    
    @androidx.room.Query(value = "SELECT * FROM my_parts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllOnce(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.beybladeX.app.data.OwnedPart>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.beybladeX.app.data.OwnedPart> parts, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM my_parts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}