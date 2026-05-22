package com.beybladeX.app.ui.catalog

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.beybladeX.app.R
import kotlin.Int
import kotlin.String

public class CatalogFragmentDirections private constructor() {
  private data class ActionCatalogToDetail(
    public val partId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_catalog_to_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("partId", this.partId)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionCatalogToDetail(partId: String): NavDirections = ActionCatalogToDetail(partId)
  }
}
