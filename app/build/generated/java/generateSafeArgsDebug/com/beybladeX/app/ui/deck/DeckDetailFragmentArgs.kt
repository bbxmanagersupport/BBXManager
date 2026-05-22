package com.beybladeX.app.ui.deck

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class DeckDetailFragmentArgs(
  public val deckId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("deckId", this.deckId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("deckId", this.deckId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): DeckDetailFragmentArgs {
      bundle.setClassLoader(DeckDetailFragmentArgs::class.java.classLoader)
      val __deckId : Long
      if (bundle.containsKey("deckId")) {
        __deckId = bundle.getLong("deckId")
      } else {
        throw IllegalArgumentException("Required argument \"deckId\" is missing and does not have an android:defaultValue")
      }
      return DeckDetailFragmentArgs(__deckId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): DeckDetailFragmentArgs {
      val __deckId : Long?
      if (savedStateHandle.contains("deckId")) {
        __deckId = savedStateHandle["deckId"]
        if (__deckId == null) {
          throw IllegalArgumentException("Argument \"deckId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"deckId\" is missing and does not have an android:defaultValue")
      }
      return DeckDetailFragmentArgs(__deckId)
    }
  }
}
