package com.beybladeX.app.ui.myparts

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.beybladeX.app.R
import com.beybladeX.app.data.OwnedPartDetail
import com.beybladeX.app.data.displayName
import com.beybladeX.app.databinding.ItemOwnedPartBinding

class OwnedPartAdapter(
    private val onRemove: (OwnedPartDetail) -> Unit,
    private val onAdd: (OwnedPartDetail) -> Unit,
    private val onDelete: (OwnedPartDetail) -> Unit,
    private val onItemClick: (OwnedPartDetail) -> Unit = {},
) : ListAdapter<OwnedPartDetail, OwnedPartAdapter.VH>(DIFF) {

    inner class VH(private val b: ItemOwnedPartBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(part: OwnedPartDetail) {
            b.root.setOnClickListener { onItemClick(part) }
            b.partName.text = part.name
            b.partType.text = "${part.type.displayName} · ${part.spinDirection.displayName}"
            b.quantity.text = "×${part.quantity}"
            b.statLine.text = buildString {
                append("ATK ${part.attack}  DEF ${part.defense}  STA ${part.stamina}")
                if (part.balance > 0) append("  DSH ${part.balance}")
            }
            b.weightText.text = "${part.weight}g"
            
            b.partImage.load(part.imageUrl) {
                placeholder(R.drawable.ic_no_image)
                error(R.drawable.ic_no_image)
                crossfade(true)
            }

            b.removeBtn.setOnClickListener { onRemove(part) }
            b.addBtn.setOnClickListener { onAdd(part) }
            b.deleteBtn.setOnClickListener { onDelete(part) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemOwnedPartBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<OwnedPartDetail>() {
            override fun areItemsTheSame(a: OwnedPartDetail, b: OwnedPartDetail) = a.id == b.id
            override fun areContentsTheSame(a: OwnedPartDetail, b: OwnedPartDetail) = a == b
        }
    }
}
