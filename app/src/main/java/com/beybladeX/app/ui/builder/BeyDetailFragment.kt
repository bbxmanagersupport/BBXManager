package com.beybladeX.app.ui.builder

import android.os.Bundle
import android.view.*
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import coil.load
import com.beybladeX.app.R
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.PartType
import com.beybladeX.app.databinding.FragmentBeyDetailBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class BeyDetailFragment : Fragment() {
    private var _binding: FragmentBeyDetailBinding? = null
    private val binding get() = _binding!!
    private val vm: BeyDetailViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBeyDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val beyId = arguments?.getLong("beyId") ?: return
        vm.load(beyId)

        viewLifecycleOwner.lifecycleScope.launch {
            vm.detail.collectLatest { detail ->
                detail ?: return@collectLatest
                val bey = detail.bey
                binding.detailName.text = bey.name

                // Bind each part row
                for ((label, part) in detail.parts) {
                    when (label) {
                        "Lock Chip"    -> bindRow(binding.rowLockChip,   binding.imgLockChip,   binding.nameLockChip,   part)
                        "Blade"        -> bindRow(binding.rowBlade,       binding.imgBlade,       binding.nameBlade,       part)
                        "Over Blade"   -> bindRow(binding.rowOverBlade,   binding.imgOverBlade,   binding.nameOverBlade,   part)
                        "Assist Blade" -> bindRow(binding.rowAssistBlade, binding.imgAssistBlade, binding.nameAssistBlade, part)
                        "Ratchet"      -> bindRow(binding.rowRatchet,     binding.imgRatchet,     binding.nameRatchet,     part)
                        "Bit"          -> bindRow(binding.rowBit,         binding.imgBit,         binding.nameBit,         part)
                    }
                }

                // Stats
                val maxStat = 160
                binding.dComboAttack.text  = getString(R.string.combo_attack, bey.totalAttack)
                binding.dComboDefense.text = getString(R.string.combo_defense, bey.totalDefense)
                binding.dComboStamina.text = getString(R.string.combo_stamina, bey.totalStamina)
                binding.dComboBalance.text = if (bey.totalBalance > 0) getString(R.string.combo_dash_val, bey.totalBalance) else getString(R.string.combo_dash_none)
                binding.dComboBurst.text   = getString(R.string.combo_burst, bey.totalBurstResistance)
                binding.dComboWeight.text  = getString(R.string.combo_weight, bey.totalWeight)

                binding.dBarAttack.progress  = (bey.totalAttack * 100) / maxStat
                binding.dBarDefense.progress = (bey.totalDefense * 100) / maxStat
                binding.dBarStamina.progress = (bey.totalStamina * 100) / maxStat
                binding.dBarBalance.progress = if (bey.totalBalance > 0) (bey.totalBalance * 100) / maxStat else 0
                binding.dBarBurst.progress   = (bey.totalBurstResistance * 100) / maxStat
            }
        }
    }

    private fun bindRow(row: View, image: android.widget.ImageView, nameText: android.widget.TextView, part: BeyPart?) {
        row.isVisible = true
        nameText.text = part?.name ?: "—"
        image.load(part?.imageUrl) {
            placeholder(R.drawable.ic_no_image)
            error(R.drawable.ic_no_image)
            crossfade(true)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
