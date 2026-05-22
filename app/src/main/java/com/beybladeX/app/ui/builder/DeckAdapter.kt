package com.beybladeX.app.ui.deck

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.beybladeX.app.databinding.ItemDeckCardBinding
import com.beybladeX.app.ui.deck.DeckViewModel.DeckDetail

class DeckAdapter(
    private val onEdit: (DeckDetail) -> Unit,
    private val onDelete: (DeckDetail) -> Unit
) : ListAdapter<DeckDetail, DeckAdapter.VH>(DIFF) {

    var onItemClick: ((DeckDetail) -> Unit)? = null

    inner class VH(private val b: ItemDeckCardBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(detail: DeckDetail) {
            b.deckName.text  = detail.deck.name
            b.deckBey1.text  = detail.bey1.name
            b.deckBey2.text  = detail.bey2.name
            b.deckBey3.text  = detail.bey3.name
            b.deckStatAttack.text  = "ATK ${detail.totalAttack}"
            b.deckStatDefense.text = "DEF ${detail.totalDefense}"
            b.deckStatStamina.text = "STA ${detail.totalStamina}"
            b.deckStatWeight.text  = "${"%.1f".format(detail.totalWeight)}g"
            b.root.setOnClickListener { onItemClick?.invoke(detail) }
            b.deckEditBtn.setOnClickListener { onEdit(detail) }
            b.deckDeleteBtn.setOnClickListener { onDelete(detail) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemDeckCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<DeckDetail>() {
            override fun areItemsTheSame(a: DeckDetail, b: DeckDetail) = a.deck.id == b.deck.id
            override fun areContentsTheSame(a: DeckDetail, b: DeckDetail) = a == b
        }
    }
}
