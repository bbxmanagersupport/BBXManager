package com.beybladeX.app.ui.myparts

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.beybladeX.app.R
import kotlin.Int
import kotlin.String

public class MyPartsFragmentDirections private constructor() {
  private data class ActionMypartsToPartDetail(
    public val partId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_myparts_to_part_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("partId", this.partId)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionMypartsToPartDetail(partId: String): NavDirections = ActionMypartsToPartDetail(partId)
  }
}
