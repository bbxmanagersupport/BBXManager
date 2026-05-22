package com.beybladeX.app.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.beybladeX.app.R
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.PartType
import com.beybladeX.app.data.SpinDirection
import com.beybladeX.app.data.displayName
import com.beybladeX.app.databinding.ItemPartCardBinding
import coil.load

class PartAdapter(
    private val onItemClick: (BeyPart) -> Unit,
    private val onToggleOwned: (BeyPart) -> Unit
) : ListAdapter<BeyPart, PartAdapter.VH>(DIFF) {

    private var ownedIds: Set<String> = emptySet()

    fun setOwnedIds(ids: Set<String>) {
        ownedIds = ids
        notifyDataSetChanged()
    }

    inner class VH(private val b: ItemPartCardBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(part: BeyPart) {
            b.partName.text = part.name
            b.partType.text = part.type.displayName
            val aliasList = part.aliases?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }
            if (!aliasList.isNullOrEmpty()) {
                b.partAliases.isVisible = true
                b.partAliases.text = b.root.context.getString(R.string.part_card_aliases, aliasList.joinToString(", "))
            } else {
                b.partAliases.isVisible = false
            }
            val showSpin = part.type in setOf(
                PartType.BLADE, PartType.MAIN_BLADE, PartType.ASSIST_BLADE,
                PartType.METAL_BLADE, PartType.OVER_BLADE, PartType.RATCHET_INTEGRATED_BLADE
            )
            b.partSpin.isVisible = showSpin
            if (showSpin) b.partSpin.text = if (part.spinDirection == SpinDirection.LEFT) "L" else "R"
            b.barAttack.progress = part.attack
            b.barDefense.progress = part.defense
            b.barStamina.progress = part.stamina
            b.barBalance.progress = part.balance
            b.statAttack.text = "${part.attack}"
            b.statDefense.text = "${part.defense}"
            b.statStamina.text = "${part.stamina}"
            b.statBalance.text = "${part.balance}"
            b.statBalanceRow.isVisible = part.balance > 0
            b.statBurstRow.isVisible = part.burstResistance > 0
            if (part.burstResistance > 0) {
                b.barBurst.progress = part.burstResistance
                b.statBurst.text = "${part.burstResistance}"
            }
            b.weightText.text = "${part.weight}g"

            // Set Image with Coil
            b.partImage.load(part.imageUrl) {
                placeholder(R.drawable.ic_no_image)
                error(R.drawable.ic_no_image)
                crossfade(true)
            }

            val owned = ownedIds.contains(part.id)
            b.ownedBtn.text = if (owned) "✓ Ho questo" else "+ Aggiungi"
            b.ownedBtn.setBackgroundColor(
                ContextCompat.getColor(b.root.context,
                    if (owned) R.color.owned_color else R.color.primary)
            )

            val typeColor = when (part.type) {
                PartType.BLADE,
                PartType.ASSIST_BLADE,
                PartType.MAIN_BLADE,
                PartType.METAL_BLADE,
                PartType.OVER_BLADE -> R.color.blade_color

                PartType.LOCK_CHIP -> R.color.lock_color

                PartType.RATCHET,
                PartType.RATCHET_INTEGRATED_BIT,
                PartType.RATCHET_INTEGRATED_BLADE -> R.color.ratchet_color

                PartType.BIT -> R.color.bit_color
            }
            b.typeIndicator.setBackgroundColor(ContextCompat.getColor(b.root.context, typeColor))

            val gradientRes = when (part.type) {
                PartType.BLADE, PartType.MAIN_BLADE, PartType.ASSIST_BLADE,
                PartType.METAL_BLADE, PartType.OVER_BLADE,
                PartType.RATCHET_INTEGRATED_BLADE -> R.drawable.gradient_blade
                PartType.LOCK_CHIP                -> R.drawable.gradient_lock
                PartType.RATCHET,
                PartType.RATCHET_INTEGRATED_BIT  -> R.drawable.gradient_ratchet
                PartType.BIT                     -> R.drawable.gradient_bit
            }
            b.imageContainer.setBackgroundResource(gradientRes)

            b.root.setOnClickListener { onItemClick(part) }
            b.ownedBtn.setOnClickListener { onToggleOwned(part) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemPartCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<BeyPart>() {
            override fun areItemsTheSame(a: BeyPart, b: BeyPart) = a.id == b.id
            override fun areContentsTheSame(a: BeyPart, b: BeyPart) = a == b
        }
    }
}
