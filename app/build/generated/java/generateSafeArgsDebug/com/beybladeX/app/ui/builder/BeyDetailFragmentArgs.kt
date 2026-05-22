package com.beybladeX.app.ui.builder

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class BeyDetailFragmentArgs(
  public val beyId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("beyId", this.beyId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("beyId", this.beyId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): BeyDetailFragmentArgs {
      bundle.setClassLoader(BeyDetailFragmentArgs::class.java.classLoader)
      val __beyId : Long
      if (bundle.containsKey("beyId")) {
        __beyId = bundle.getLong("beyId")
      } else {
        throw IllegalArgumentException("Required argument \"beyId\" is missing and does not have an android:defaultValue")
      }
      return BeyDetailFragmentArgs(__beyId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): BeyDetailFragmentArgs {
      val __beyId : Long?
      if (savedStateHandle.contains("beyId")) {
        __beyId = savedStateHandle["beyId"]
        if (__beyId == null) {
          throw IllegalArgumentException("Argument \"beyId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"beyId\" is missing and does not have an android:defaultValue")
      }
      return BeyDetailFragmentArgs(__beyId)
    }
  }
}
