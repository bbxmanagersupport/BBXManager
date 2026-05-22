package com.beybladeX.app.ui.catalog

import android.os.Bundle
import android.view.*
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.beybladeX.app.R
import com.beybladeX.app.data.PartType
import com.beybladeX.app.data.displayName
import com.beybladeX.app.databinding.FragmentCatalogBinding
import com.google.android.material.chip.Chip
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class CatalogFragment : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private val vm: CatalogViewModel by viewModels()
    private lateinit var adapter: PartAdapter
    private lateinit var chipTutti: Chip

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = PartAdapter(
            onItemClick = { part ->
                val action = CatalogFragmentDirections.actionCatalogToDetail(part.id)
                findNavController().navigate(action)
            },
            onToggleOwned = { part -> vm.toggleOwned(part.id) }
        )
        binding.recycler.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recycler.adapter = adapter

        setupLineTabs()
        setupTypeChips()
        binding.searchInput.addTextChangedListener { vm.setSearch(it?.toString() ?: "") }
        binding.retryBtn.setOnClickListener { vm.loadFromWiki() }
        binding.refreshBtn.setOnClickListener { vm.refreshFromWiki() }

        viewLifecycleOwner.lifecycleScope.launch {
            launch {
                vm.parts.collectLatest { parts ->
                    adapter.submitList(parts)
                    binding.emptyText.isVisible = parts.isEmpty() &&
                        vm.syncState.value == SyncState.Idle
                    // Also keep refresh button in sync: it depends on parts being loaded
                    binding.refreshBtn.isVisible = parts.isNotEmpty()
                }
            }
            launch {
                vm.typeFilt.collectLatest { type ->
                    if (type == null && ::chipTutti.isInitialized) chipTutti.isChecked = true
                }
            }
            launch {
                vm.availableTypes.collectLatest { available ->
                    for (i in 0 until binding.typeChips.childCount) {
                        val chip = binding.typeChips.getChildAt(i) as? Chip ?: continue
                        val type = chip.tag as? PartType
                        chip.isVisible = type == null || type in available
                    }
                }
            }
            launch {
                vm.ownedIds.collectLatest { ids -> adapter.setOwnedIds(ids) }
            }
            launch {
                combine(vm.parts, vm.typeFilt) { parts, type -> parts.size to type }
                    .collectLatest { (count, type) ->
                        binding.catalogCount.isVisible = count > 0
                        binding.catalogCount.text = if (type != null)
                            getString(R.string.catalog_count_type, count, type.displayName)
                        else
                            getString(R.string.catalog_count_all, count)
                    }
            }
            launch {
                vm.syncState.collectLatest { state ->
                    val hasParts = vm.parts.value.isNotEmpty()
                    val isLoading = state == SyncState.Loading
                    // Thin progress bar: only during background refresh (list already visible)
                    binding.syncProgress.isVisible = isLoading && hasParts
                    binding.syncLabel.isVisible    = isLoading && hasParts
                    // Full-screen spinner: only on first load (empty catalog)
                    binding.loadingGroup.isVisible = isLoading && !hasParts
                    // Error
                    binding.errorGroup.isVisible = state is SyncState.Error
                    binding.errorText.text = (state as? SyncState.Error)?.message.orEmpty()
                    // No changes
                    if (state == SyncState.NoChanges) {
                        Snackbar.make(binding.root, getString(R.string.no_new_parts), Snackbar.LENGTH_SHORT).show()
                        vm.resetState()
                    }
                    // Refresh button: visible when catalog has data, disabled while loading
                    binding.refreshBtn.isVisible = hasParts
                    binding.refreshBtn.isEnabled = !isLoading
                }
            }
        }
    }

    private fun setupTypeChips() {
        val group = binding.typeChips
        chipTutti = Chip(requireContext()).apply {
            text = getString(R.string.chip_all)
            isCheckable = true
            isChecked = true
        }
        group.addView(chipTutti)

        val labels = listOf(
            PartType.BLADE                  to "Blade",
            PartType.RATCHET                to "Ratchet",
            PartType.BIT                    to "Bit",
            PartType.LOCK_CHIP              to "Lock Chip",
            PartType.ASSIST_BLADE           to "Assist Blade",
            PartType.MAIN_BLADE             to "Main Blade",
            PartType.METAL_BLADE            to "Metal Blade",
            PartType.OVER_BLADE             to "Over Blade",
            PartType.RATCHET_INTEGRATED_BIT to "R.I. Bit",
            PartType.RATCHET_INTEGRATED_BLADE to "R.I. Blade"
        )
        labels.forEach { (type, label) ->
            group.addView(Chip(requireContext()).apply {
                text = label
                isCheckable = true
                tag = type
            })
        }

        group.setOnCheckedStateChangeListener { g, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            val tag = g.findViewById<Chip>(checkedIds[0])?.tag
            vm.setTypeFilter(tag as? PartType)
        }
    }

    private fun setupLineTabs() {
        binding.lineTabs.addTab(binding.lineTabs.newTab().setText(getString(R.string.tab_all_lines)))
        binding.lineTabs.addTab(binding.lineTabs.newTab().setText("BX"))
        binding.lineTabs.addTab(binding.lineTabs.newTab().setText("CX"))
        binding.lineTabs.addTab(binding.lineTabs.newTab().setText("UX"))
        binding.lineTabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                vm.setLineFilter(when (tab?.position) {
                    1 -> "Basic Line"
                    2 -> "Custom Line"
                    3 -> "Unique Line"
                    else -> null
                })
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
