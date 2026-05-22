package com.beybladeX.app.ui.myparts

import android.os.Bundle
import android.view.*
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.beybladeX.app.R
import com.beybladeX.app.data.PartType
import com.beybladeX.app.data.displayName
import com.beybladeX.app.databinding.FragmentMyPartsBinding
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class MyPartsFragment : Fragment() {
    private var _binding: FragmentMyPartsBinding? = null
    private val binding get() = _binding!!
    private val vm: MyPartsViewModel by viewModels()
    private lateinit var adapter: OwnedPartAdapter
    private lateinit var chipTutti: Chip

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMyPartsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = OwnedPartAdapter(
            onRemove = { part ->
                if (part.quantity <= 1) {
                    showDeleteConfirm(
                        getString(R.string.confirm_zero_qty_msg, part.name)
                    ) { vm.delete(part.id) }
                } else {
                    vm.remove(part.id)
                }
            },
            onAdd    = { vm.add(it.id) },
            onDelete = { part ->
                showDeleteConfirm(
                    getString(R.string.confirm_delete_msg, part.name)
                ) { vm.delete(part.id) }
            },
            onItemClick = { part ->
                findNavController().navigate(
                    R.id.action_myparts_to_part_detail,
                    bundleOf("partId" to part.id)
                )
            },
        )
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        setupTypeChips()
        binding.searchInput.addTextChangedListener { vm.setSearch(it?.toString() ?: "") }

        viewLifecycleOwner.lifecycleScope.launch {
            launch {
                vm.ownedParts.collectLatest { parts ->
                    adapter.submitList(parts)
                    binding.emptyText.isVisible = parts.isEmpty()
                }
            }
            launch {
                combine(vm.ownedParts, vm.totalCatalogCount) { owned, total -> owned.size to total }
                    .collectLatest { (owned, total) ->
                        binding.totalCount.text = if (total > 0)
                            getString(R.string.collection_owned_of, owned, total)
                        else
                            getString(R.string.catalog_count_all, owned)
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
                vm.typeFilt.collectLatest { type ->
                    if (type == null && ::chipTutti.isInitialized) chipTutti.isChecked = true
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
            PartType.BLADE                    to "Blade",
            PartType.RATCHET                  to "Ratchet",
            PartType.BIT                      to "Bit",
            PartType.LOCK_CHIP                to "Lock Chip",
            PartType.ASSIST_BLADE             to "Assist Blade",
            PartType.MAIN_BLADE               to "Main Blade",
            PartType.METAL_BLADE              to "Metal Blade",
            PartType.OVER_BLADE               to "Over Blade",
            PartType.RATCHET_INTEGRATED_BIT   to "R.I. Bit",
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
            vm.setFilter(tag as? PartType)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }

    private fun showDeleteConfirm(message: String, onConfirm: () -> Unit) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.confirm_delete_title)
            .setMessage(message)
            .setPositiveButton(R.string.btn_delete) { _, _ -> onConfirm() }
            .setNegativeButton(R.string.btn_cancel, null)
            .show()
    }
}
