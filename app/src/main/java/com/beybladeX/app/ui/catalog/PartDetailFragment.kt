package com.beybladeX.app.ui.catalog

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.core.view.isVisible
import coil.load
import com.beybladeX.app.R
import com.beybladeX.app.data.PartType
import com.beybladeX.app.data.displayName
import com.beybladeX.app.databinding.FragmentPartDetailBinding
import kotlinx.coroutines.launch

class PartDetailFragment : Fragment() {
    private var _binding: FragmentPartDetailBinding? = null
    private val binding get() = _binding!!
    private val args: PartDetailFragmentArgs by navArgs()
    private val vm: CatalogViewModel by viewModels({ requireParentFragment().requireParentFragment() })

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPartDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            // Use separate ViewModel for detail to load by id
            val detailVm: PartDetailViewModel by viewModels()
            detailVm.load(args.partId)
            detailVm.part.observe(viewLifecycleOwner) { part ->
                if (part == null) return@observe
                binding.detailName.text = part.name
                val bladeTypes = setOf(
                    PartType.BLADE, PartType.MAIN_BLADE, PartType.ASSIST_BLADE,
                    PartType.METAL_BLADE, PartType.OVER_BLADE, PartType.RATCHET_INTEGRATED_BLADE
                )
                binding.detailType.text = if (part.type in bladeTypes)
                    "${part.type.displayName} · ${part.spinDirection.displayName}"
                else
                    part.type.displayName
                val aliasList = part.aliases?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }
                if (!aliasList.isNullOrEmpty()) {
                    binding.detailAliases.isVisible = true
                    binding.detailAliases.text = getString(R.string.detail_also_known_as, aliasList.joinToString(", "))
                } else {
                    binding.detailAliases.isVisible = false
                }
                binding.detailDescription.text = part.description
                binding.detailWeight.text = getString(R.string.stat_weight, part.weight)

                val jp = part.releaseDateJp
                binding.detailReleaseJp.isVisible = !jp.isNullOrBlank()
                if (!jp.isNullOrBlank()) {
                    binding.detailReleaseJp.text = getString(R.string.release_date_jp, jp)
                }
                
                binding.detailImage.load(part.imageUrl) {
                    placeholder(R.drawable.ic_no_image)
                    error(R.drawable.ic_no_image)
                    crossfade(true)
                }

                binding.barAttack.progress = part.attack
                binding.barDefense.progress = part.defense
                binding.barStamina.progress = part.stamina
                binding.labelAttack.text = getString(R.string.stat_attack_val, part.attack)
                binding.labelDefense.text = getString(R.string.stat_defense_val, part.defense)
                binding.labelStamina.text = getString(R.string.stat_stamina_val, part.stamina)
                val hasDash = part.balance > 0
                binding.labelBalance.isVisible = hasDash
                binding.barBalance.isVisible = hasDash
                if (hasDash) {
                    binding.barBalance.progress = part.balance
                    binding.labelBalance.text = getString(R.string.stat_dash_val, part.balance)
                }

                val hasBr = part.burstResistance > 0
                binding.labelBurst.isVisible = hasBr
                binding.barBurst.isVisible = hasBr
                if (hasBr) {
                    binding.labelBurst.text = getString(R.string.stat_burst_val, part.burstResistance)
                    binding.barBurst.progress = part.burstResistance
                }

                val avail = part.availability
                val availParts  = avail?.split("§")
                val ttAvail     = availParts?.getOrNull(0)?.trim()?.takeIf { it.isNotBlank() }
                val hasbroAvail = availParts?.getOrNull(1)?.trim()?.takeIf { it.isNotBlank() }
                binding.availabilityCard.isVisible         = ttAvail != null || hasbroAvail != null
                binding.availabilityTtHeader.isVisible     = ttAvail != null
                binding.detailAvailabilityTt.isVisible     = ttAvail != null
                binding.detailAvailabilityTt.text          = ttAvail ?: ""
                binding.availabilityHasbroHeader.isVisible = hasbroAvail != null
                binding.detailAvailabilityHasbro.isVisible = hasbroAvail != null
                binding.detailAvailabilityHasbro.text      = hasbroAvail ?: ""
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
