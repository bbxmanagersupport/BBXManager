package com.beybladeX.app.ui.catalog

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class PartDetailFragmentArgs(
  public val partId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("partId", this.partId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("partId", this.partId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): PartDetailFragmentArgs {
      bundle.setClassLoader(PartDetailFragmentArgs::class.java.classLoader)
      val __partId : String?
      if (bundle.containsKey("partId")) {
        __partId = bundle.getString("partId")
        if (__partId == null) {
          throw IllegalArgumentException("Argument \"partId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"partId\" is missing and does not have an android:defaultValue")
      }
      return PartDetailFragmentArgs(__partId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): PartDetailFragmentArgs {
      val __partId : String?
      if (savedStateHandle.contains("partId")) {
        __partId = savedStateHandle["partId"]
        if (__partId == null) {
          throw IllegalArgumentException("Argument \"partId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"partId\" is missing and does not have an android:defaultValue")
      }
      return PartDetailFragmentArgs(__partId)
    }
  }
}
