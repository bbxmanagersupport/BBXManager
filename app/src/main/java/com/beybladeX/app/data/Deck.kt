package com.beybladeX.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** A tournament-legal deck: 3 combos where no single part is used more than once. */
@Entity(tableName = "my_decks")
data class Deck(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val bey1Id: Long,
    val bey2Id: Long,
    val bey3Id: Long
)
