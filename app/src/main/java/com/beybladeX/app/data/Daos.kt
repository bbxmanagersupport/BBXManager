package com.beybladeX.app.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BeyPartDao {
    @Query("SELECT * FROM catalog_parts ORDER BY type, name")
    fun getAll(): Flow<List<BeyPart>>

    @Query("SELECT * FROM catalog_parts WHERE type = :type ORDER BY name")
    fun getByType(type: PartType): Flow<List<BeyPart>>

    @Query("SELECT * FROM catalog_parts WHERE id = :id")
    suspend fun getById(id: String): BeyPart?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(parts: List<BeyPart>)

    @Query("SELECT COUNT(*) FROM catalog_parts")
    suspend fun count(): Int

    /**
     * Removes catalog entries that are no longer on the wiki and are not owned by the user.
     * Call AFTER insertAll() so owned parts are never wiped mid-sync.
     */
    @Query("DELETE FROM catalog_parts WHERE id NOT IN (:keepIds) AND id NOT IN (SELECT partId FROM my_parts)")
    suspend fun pruneUnowned(keepIds: List<String>)

    @Query("DELETE FROM catalog_parts")
    suspend fun deleteAll()
}

@Dao
interface OwnedPartDao {
    @RewriteQueriesToDropUnusedColumns
    @Query("""
        SELECT c.*, o.quantity 
        FROM catalog_parts c 
        INNER JOIN my_parts o ON c.id = o.partId
    """)
    fun getOwnedWithDetails(): Flow<List<OwnedPartDetail>>

    @Query("SELECT * FROM my_parts WHERE partId = :partId")
    suspend fun getOwned(partId: String): OwnedPart?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(owned: OwnedPart)

    @Delete
    suspend fun delete(owned: OwnedPart)

    @Query("SELECT partId FROM my_parts")
    fun getOwnedIds(): Flow<List<String>>

    @Query("SELECT * FROM my_parts")
    suspend fun getAllOnce(): List<OwnedPart>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(parts: List<OwnedPart>)

    @Query("DELETE FROM my_parts")
    suspend fun deleteAll()
}

@Dao
interface BeybladeDao {
    @Query("SELECT * FROM my_beys ORDER BY name")
    fun getAll(): Flow<List<Beyblade>>

    @Query("SELECT * FROM my_beys WHERE id = :id")
    suspend fun getById(id: Long): Beyblade?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bey: Beyblade): Long

    @Delete
    suspend fun delete(bey: Beyblade)

    @Query("SELECT * FROM my_beys ORDER BY name")
    suspend fun getAllOnce(): List<Beyblade>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(beys: List<Beyblade>)

    @Query("DELETE FROM my_beys")
    suspend fun deleteAll()
}

@Dao
interface DeckDao {
    @Query("SELECT * FROM my_decks ORDER BY name")
    fun getAll(): Flow<List<Deck>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(deck: Deck): Long

    @Delete
    suspend fun delete(deck: Deck)

    @Query("SELECT * FROM my_decks")
    suspend fun getAllOnce(): List<Deck>

    @Query("DELETE FROM my_decks")
    suspend fun deleteAll()

    @Query("SELECT * FROM my_decks WHERE id = :id")
    suspend fun getById(id: Long): Deck?
}

/** Flat projection used by the owned-parts list query. */
data class OwnedPartDetail(
    val id: String,
    val name: String,
    val type: PartType,
    val spinDirection: SpinDirection,
    val attack: Int,
    val defense: Int,
    val stamina: Int,
    val balance: Int,
    val burstResistance: Int,
    val weight: Float,
    val system: String,
    val description: String,
    val imageUrl: String?,
    val quantity: Int
)
