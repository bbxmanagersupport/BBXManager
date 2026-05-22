package com.beybladeX.app.ui.builder

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.beybladeX.app.R
import kotlin.Int
import kotlin.Long

public class BuilderFragmentDirections private constructor() {
  private data class ActionBuilderToBeyDetail(
    public val beyId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_builder_to_bey_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("beyId", this.beyId)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionBuilderToBeyDetail(beyId: Long): NavDirections = ActionBuilderToBeyDetail(beyId)
  }
}
