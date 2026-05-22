package com.beybladeX.app.ui.deck

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.beybladeX.app.R
import kotlin.Int
import kotlin.Long

public class DeckFragmentDirections private constructor() {
  private data class ActionDeckToDeckDetail(
    public val deckId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_deck_to_deck_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("deckId", this.deckId)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionDeckToDeckDetail(deckId: Long): NavDirections = ActionDeckToDeckDetail(deckId)
  }
}
