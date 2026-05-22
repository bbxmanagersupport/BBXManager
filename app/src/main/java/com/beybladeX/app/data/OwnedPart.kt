package com.beybladeX.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Tracks which catalog parts the user actually owns and how many. */
@Entity(tableName = "my_parts")
data class OwnedPart(
    @PrimaryKey val partId: String,
    val quantity: Int = 1
)
