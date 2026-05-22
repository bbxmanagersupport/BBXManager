package com.beybladeX.app.ui.deck

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.beybladeX.app.R
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.databinding.FragmentDeckDetailBinding
import com.beybladeX.app.databinding.IncludeComboStatsBinding
import com.beybladeX.app.ui.deck.DeckDetailViewModel.DeckDetailData
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class DeckDetailFragment : Fragment() {
    private var _binding: FragmentDeckDetailBinding? = null
    private val binding get() = _binding!!
    private val vm: DeckDetailViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDeckDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val deckId = arguments?.getLong("deckId") ?: return
        vm.load(deckId)

        viewLifecycleOwner.lifecycleScope.launch {
            vm.detail.collectLatest { data ->
                data ?: return@collectLatest
                binding.ddTitle.text = data.deck.name
                binding.ddCombo1Title.text = getString(R.string.deck_detail_combo1, data.combo1.bey.name)
                binding.ddCombo2Title.text = getString(R.string.deck_detail_combo2, data.combo2.bey.name)
                binding.ddCombo3Title.text = getString(R.string.deck_detail_combo3, data.combo3.bey.name)
                bindStats(binding.ddCombo1Stats, data.combo1.bey)
                bindStats(binding.ddCombo2Stats, data.combo2.bey)
                bindStats(binding.ddCombo3Stats, data.combo3.bey)
                bindTotalStats(binding.ddTotalStats, data)
            }
        }
    }

    private fun bindStats(b: IncludeComboStatsBinding, bey: Beyblade) {
        val max = 160
        b.statAttackLabel.text  = getString(R.string.stat_attack_fmt, bey.totalAttack)
        b.statDefenseLabel.text = getString(R.string.stat_defense_fmt, bey.totalDefense)
        b.statStaminaLabel.text = getString(R.string.stat_stamina_fmt, bey.totalStamina)
        b.statBalanceLabel.text = if (bey.totalBalance > 0) getString(R.string.stat_balance_fmt, bey.totalBalance)
                                  else getString(R.string.stat_balance_none)
        b.statBurstLabel.text   = getString(R.string.stat_burst_fmt, bey.totalBurstResistance)
        b.statWeightLabel.text  = getString(R.string.stat_weight_fmt, bey.totalWeight)

        b.barAttack.progress  = (bey.totalAttack  * 100) / max
        b.barDefense.progress = (bey.totalDefense * 100) / max
        b.barStamina.progress = (bey.totalStamina * 100) / max
        b.barBalance.progress = if (bey.totalBalance > 0) (bey.totalBalance * 100) / max else 0
        b.barBurst.progress   = (bey.totalBurstResistance * 100) / max
    }

    private fun bindTotalStats(b: IncludeComboStatsBinding, data: DeckDetailData) {
        // For deck totals the max scale is 3x a single combo max
        val max = 480
        b.statAttackLabel.text  = getString(R.string.stat_attack_fmt, data.totalAttack)
        b.statDefenseLabel.text = getString(R.string.stat_defense_fmt, data.totalDefense)
        b.statStaminaLabel.text = getString(R.string.stat_stamina_fmt, data.totalStamina)
        b.statBalanceLabel.text = if (data.totalBalance > 0) getString(R.string.stat_balance_fmt, data.totalBalance)
                                  else getString(R.string.stat_balance_none)
        b.statBurstLabel.text   = getString(R.string.stat_burst_fmt, data.totalBurstResistance)
        b.statWeightLabel.text  = getString(R.string.stat_weight_fmt, data.totalWeight)

        b.barAttack.progress  = (data.totalAttack  * 100) / max
        b.barDefense.progress = (data.totalDefense * 100) / max
        b.barStamina.progress = (data.totalStamina * 100) / max
        b.barBalance.progress = if (data.totalBalance > 0) (data.totalBalance * 100) / max else 0
        b.barBurst.progress   = (data.totalBurstResistance * 100) / max
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
