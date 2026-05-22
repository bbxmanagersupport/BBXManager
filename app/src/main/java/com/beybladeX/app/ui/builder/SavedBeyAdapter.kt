package com.beybladeX.app.ui.builder

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.databinding.ItemSavedBeyBinding

class SavedBeyAdapter(
    private val onItemClick: (Beyblade) -> Unit,
    private val onEdit: (Beyblade) -> Unit,
    private val onDelete: (Beyblade) -> Unit
) : ListAdapter<Beyblade, SavedBeyAdapter.VH>(DIFF) {

    inner class VH(private val b: ItemSavedBeyBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(bey: Beyblade) {
            b.beyName.text = bey.name
            b.statsLine.text = "ATK ${bey.totalAttack}  DEF ${bey.totalDefense}  STA ${bey.totalStamina}  DAL ${bey.totalBalance}  BR ${bey.totalBurstResistance}"
            b.weightText.text = "${"%.1f".format(bey.totalWeight)}g"
            b.root.setOnClickListener { onItemClick(bey) }
            b.editBtn.setOnClickListener { onEdit(bey) }
            b.deleteBtn.setOnClickListener { onDelete(bey) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemSavedBeyBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Beyblade>() {
            override fun areItemsTheSame(a: Beyblade, b: Beyblade) = a.id == b.id
            override fun areContentsTheSame(a: Beyblade, b: Beyblade) = a == b
        }
    }
}
