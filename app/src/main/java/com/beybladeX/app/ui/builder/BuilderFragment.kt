package com.beybladeX.app.ui.builder

import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.beybladeX.app.data.BeyPart
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.data.PartType
import com.beybladeX.app.databinding.DialogEditComboBinding
import com.beybladeX.app.databinding.FragmentBuilderBinding
import com.beybladeX.app.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class BuilderFragment : Fragment() {
    private var _binding: FragmentBuilderBinding? = null
    private val binding get() = _binding!!
    private val vm: BuilderViewModel by viewModels()
    private lateinit var savedAdapter: SavedBeyAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBuilderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        savedAdapter = SavedBeyAdapter(
            onItemClick = { bey ->
                findNavController().navigate(
                    R.id.action_builder_to_bey_detail,
                    bundleOf("beyId" to bey.id)
                )
            },
            onEdit = { bey -> showEditComboDialog(bey) },
            onDelete = { bey ->
                showDeleteConfirm(bey.name) { vm.deleteBey(bey) }
            }
        )
        binding.savedRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.savedRecycler.adapter = savedAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            // Load part lists into spinners
            launch { vm.allBlades.collectLatest    { binding.bladeSpinner.adapter       = partAdapter(it) } }
            launch { vm.lockChips.collectLatest    { binding.lockChipSpinner.adapter    = partAdapter(it) } }
            launch { vm.overBlades.collectLatest   { binding.overBladeSpinner.adapter   = partAdapter(it) } }
            launch { vm.assistBlades.collectLatest { binding.assistBladeSpinner.adapter = partAdapter(it) } }
            launch { vm.allRatchets.collectLatest  { binding.ratchetSpinner.adapter     = partAdapter(it) } }
            launch { vm.bits.collectLatest         { binding.bitSpinner.adapter         = partAdapter(it) } }

            // Show/hide CX and Over Blade sections based on selected blade type
            launch { vm.showCxSection.collectLatest { binding.cxSection.isVisible = it } }
            launch { vm.showOverBlade.collectLatest { binding.overBladeSection.isVisible = it } }
            // Show/hide Ratchet based on blade type (hidden for Ratchet-Integrated-Blade)
            launch {
                vm.showRatchet.collectLatest { show ->
                    binding.ratchetSection.isVisible = show
                    if (show) {
                        // Re-sync ViewModel with spinner's current selection (lost when RIB was active)
                        val pos = binding.ratchetSpinner.selectedItemPosition
                        if (pos >= 0) {
                            (binding.ratchetSpinner.adapter?.getItem(pos) as? BeyPart)
                                ?.let { vm.selectRatchet(it) }
                        }
                    }
                }
            }
            // Show/hide Bit based on ratchet type
            launch { vm.showBit.collectLatest       { binding.bitSection.isVisible = it } }

            // Combo stats
            launch {
                vm.comboStats.collectLatest { stats ->
                    binding.statsCard.isVisible = stats != null
                    stats?.let {
                        val maxStat = 160
                        binding.comboAttack.text          = getString(R.string.combo_attack, it.attack)
                        binding.comboDefense.text         = getString(R.string.combo_defense, it.defense)
                        binding.comboStamina.text         = getString(R.string.combo_stamina, it.stamina)
                        binding.comboBalance.text         = if (it.balance > 0) getString(R.string.combo_dash_val, it.balance) else getString(R.string.combo_dash_none)
                        binding.comboBurstResistance.text = getString(R.string.combo_burst, it.burstResistance)
                        binding.comboWeight.text          = getString(R.string.combo_weight, it.weight)
                        binding.barComboAttack.progress          = (it.attack * 100) / maxStat
                        binding.barComboDefense.progress         = (it.defense * 100) / maxStat
                        binding.barComboStamina.progress         = (it.stamina * 100) / maxStat
                        binding.barComboBalance.progress         = if (it.balance > 0) (it.balance * 100) / maxStat else 0
                        binding.barComboBurstResistance.progress = (it.burstResistance * 100) / maxStat
                    }
                }
            }

            launch {
                vm.myBeys.collectLatest { beys ->
                    savedAdapter.submitList(beys)
                    binding.savedTitle.isVisible = beys.isNotEmpty()
                }
            }
        }

        // Spinner listeners
        fun listener(onSelect: (BeyPart) -> Unit) = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                (p?.adapter?.getItem(pos) as? BeyPart)?.let(onSelect)
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        binding.bladeSpinner.onItemSelectedListener       = listener { vm.selectBlade(it) }
        binding.lockChipSpinner.onItemSelectedListener    = listener { vm.selectLockChip(it) }
        binding.overBladeSpinner.onItemSelectedListener   = listener { vm.selectOverBlade(it) }
        binding.assistBladeSpinner.onItemSelectedListener = listener { vm.selectAssistBlade(it) }
        binding.ratchetSpinner.onItemSelectedListener     = listener { vm.selectRatchet(it) }
        binding.bitSpinner.onItemSelectedListener         = listener { vm.selectBit(it) }

        binding.saveBtn.setOnClickListener { showSaveDialog() }
    }

    private fun partAdapter(parts: List<BeyPart>): ArrayAdapter<BeyPart> =
        object : ArrayAdapter<BeyPart>(requireContext(), android.R.layout.simple_spinner_item, parts) {
            init { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
            override fun getView(pos: Int, recycled: View?, parent: ViewGroup): View =
                (super.getView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
            override fun getDropDownView(pos: Int, recycled: View?, parent: ViewGroup): View =
                (super.getDropDownView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
        }

    private fun showSaveDialog() {        val dialogView = layoutInflater.inflate(R.layout.dialog_save_combo, null)
        val input = dialogView.findViewById<TextInputEditText>(R.id.name_input)
        val suggested = vm.suggestComboName()
        input.setText(suggested)
        input.setSelection(0, suggested.length)
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.dialog_save_title)
            .setView(dialogView)
            .setPositiveButton(R.string.btn_save) { _, _ ->
                val name = input.text?.toString()?.trim()
                if (!name.isNullOrBlank()) vm.saveCombo(name)
            }
            .setNegativeButton(R.string.btn_cancel, null)
            .show()
    }

    private fun showEditComboDialog(bey: Beyblade) {
        val blades       = vm.allBlades.value
        val ratchets     = vm.allRatchets.value
        val bits         = vm.bits.value
        val assistBlades = vm.assistBlades.value
        val overBlades   = vm.overBlades.value
        val lockChips    = vm.lockChips.value

        val dialogBinding = DialogEditComboBinding.inflate(layoutInflater)

        fun partAdapter(parts: List<BeyPart>) = object : ArrayAdapter<BeyPart>(
            requireContext(), android.R.layout.simple_spinner_item, parts
        ) {
            init { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
            override fun getView(pos: Int, recycled: View?, parent: ViewGroup) =
                (super.getView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
            override fun getDropDownView(pos: Int, recycled: View?, parent: ViewGroup) =
                (super.getDropDownView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
        }

        dialogBinding.bladeSpinner.adapter       = partAdapter(blades)
        dialogBinding.ratchetSpinner.adapter     = partAdapter(ratchets)
        dialogBinding.bitSpinner.adapter         = partAdapter(bits)
        dialogBinding.assistBladeSpinner.adapter = partAdapter(assistBlades)
        dialogBinding.overBladeSpinner.adapter   = partAdapter(overBlades)
        dialogBinding.lockChipSpinner.adapter    = partAdapter(lockChips)

        // Pre-fill name
        dialogBinding.comboNameInput.setText(bey.name)

        // Pre-select parts by ID
        blades.indexOfFirst      { it.id == bey.bladeId       }.takeIf { it >= 0 }?.let { dialogBinding.bladeSpinner.setSelection(it) }
        ratchets.indexOfFirst    { it.id == bey.ratchetId     }.takeIf { it >= 0 }?.let { dialogBinding.ratchetSpinner.setSelection(it) }
        bits.indexOfFirst        { it.id == bey.bitId         }.takeIf { it >= 0 }?.let { dialogBinding.bitSpinner.setSelection(it) }
        assistBlades.indexOfFirst{ it.id == bey.assistBladeId }.takeIf { it >= 0 }?.let { dialogBinding.assistBladeSpinner.setSelection(it) }
        overBlades.indexOfFirst  { it.id == bey.overBladeId   }.takeIf { it >= 0 }?.let { dialogBinding.overBladeSpinner.setSelection(it) }
        lockChips.indexOfFirst   { it.id == bey.lockChipId    }.takeIf { it >= 0 }?.let { dialogBinding.lockChipSpinner.setSelection(it) }

        // Show/hide sections based on selected blade
        fun updateSections(blade: BeyPart?) {
            val isCx  = blade?.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE)
            val isOB  = blade?.type == PartType.METAL_BLADE
            val isRib = blade?.type == PartType.RATCHET_INTEGRATED_BLADE
            dialogBinding.cxSection.isVisible         = isCx
            dialogBinding.overBladeSection.isVisible  = isOB
            dialogBinding.ratchetSection.isVisible    = !isRib
        }

        fun updateBitSection(ratchet: BeyPart?) {
            dialogBinding.bitSection.isVisible = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
        }

        // Compute and display live stats
        fun refreshStats() {
            val blade       = blades.getOrNull(dialogBinding.bladeSpinner.selectedItemPosition)
            val isRib       = blade?.type == PartType.RATCHET_INTEGRATED_BLADE
            val ratchet     = if (!isRib) ratchets.getOrNull(dialogBinding.ratchetSpinner.selectedItemPosition) else null
            val needBit     = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
            val bit         = if (needBit) bits.getOrNull(dialogBinding.bitSpinner.selectedItemPosition) else null
            val isCx        = blade?.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE)
            val lockChip    = if (isCx) lockChips.getOrNull(dialogBinding.lockChipSpinner.selectedItemPosition) else null
            val assistBlade = if (isCx) assistBlades.getOrNull(dialogBinding.assistBladeSpinner.selectedItemPosition) else null
            val overBlade   = if (blade?.type == PartType.METAL_BLADE) overBlades.getOrNull(dialogBinding.overBladeSpinner.selectedItemPosition) else null
            val stats = vm.computeStatsForParts(blade, ratchet, bit, assistBlade, lockChip, overBlade)
            dialogBinding.dialogStatsCard.isVisible = stats != null
            stats?.let {
                val maxStat = 160
                dialogBinding.dComboAttack.text  = getString(R.string.combo_attack, it.attack)
                dialogBinding.dComboDefense.text = getString(R.string.combo_defense, it.defense)
                dialogBinding.dComboStamina.text = getString(R.string.combo_stamina, it.stamina)
                dialogBinding.dComboBalance.text = if (it.balance > 0) getString(R.string.combo_dash_val, it.balance) else getString(R.string.combo_dash_none)
                dialogBinding.dComboBurst.text   = getString(R.string.combo_burst, it.burstResistance)
                dialogBinding.dComboWeight.text  = getString(R.string.combo_weight, it.weight)
                dialogBinding.dBarAttack.progress  = (it.attack * 100) / maxStat
                dialogBinding.dBarDefense.progress = (it.defense * 100) / maxStat
                dialogBinding.dBarStamina.progress = (it.stamina * 100) / maxStat
                dialogBinding.dBarBalance.progress = if (it.balance > 0) (it.balance * 100) / maxStat else 0
                dialogBinding.dBarBurst.progress   = (it.burstResistance * 100) / maxStat
            }
        }

        // Initial state
        val initBlade = blades.getOrNull(dialogBinding.bladeSpinner.selectedItemPosition)
        updateSections(initBlade)
        updateBitSection(ratchets.getOrNull(dialogBinding.ratchetSpinner.selectedItemPosition))
        refreshStats()

        val anySpinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) { refreshStats() }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }

        dialogBinding.bladeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                updateSections(blades.getOrNull(pos))
                refreshStats()
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        dialogBinding.ratchetSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                updateBitSection(ratchets.getOrNull(pos))
                refreshStats()
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        dialogBinding.lockChipSpinner.onItemSelectedListener    = anySpinnerListener
        dialogBinding.assistBladeSpinner.onItemSelectedListener = anySpinnerListener
        dialogBinding.overBladeSpinner.onItemSelectedListener   = anySpinnerListener
        dialogBinding.bitSpinner.onItemSelectedListener         = anySpinnerListener

        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.edit_combo_dialog_title)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.btn_save, null)
            .setNegativeButton(R.string.btn_cancel, null)
            .create()

        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val name = dialogBinding.comboNameInput.text?.toString()?.trim()
            if (name.isNullOrBlank()) {
                dialogBinding.comboNameInputLayout.error = getString(R.string.combo_name_empty)
                return@setOnClickListener
            }
            dialogBinding.comboNameInputLayout.error = null
            val blade = blades.getOrNull(dialogBinding.bladeSpinner.selectedItemPosition) ?: return@setOnClickListener
            val isRib   = blade.type == PartType.RATCHET_INTEGRATED_BLADE
            val ratchet = if (!isRib) ratchets.getOrNull(dialogBinding.ratchetSpinner.selectedItemPosition) else null
            val needBit = ratchet?.type != PartType.RATCHET_INTEGRATED_BIT
            val bit     = if (needBit) bits.getOrNull(dialogBinding.bitSpinner.selectedItemPosition) else null
            val isCx    = blade.type in setOf(PartType.MAIN_BLADE, PartType.METAL_BLADE)
            val lockChip    = if (isCx) lockChips.getOrNull(dialogBinding.lockChipSpinner.selectedItemPosition) else null
            val assistBlade = if (isCx) assistBlades.getOrNull(dialogBinding.assistBladeSpinner.selectedItemPosition) else null
            val overBlade   = if (blade.type == PartType.METAL_BLADE) overBlades.getOrNull(dialogBinding.overBladeSpinner.selectedItemPosition) else null
            vm.updateCombo(bey.id, name, blade, ratchet, bit, assistBlade, lockChip, overBlade)
            dialog.dismiss()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }

    private fun showDeleteConfirm(name: String, onConfirm: () -> Unit) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.confirm_delete_title)
            .setMessage(getString(R.string.confirm_delete_msg, name))
            .setPositiveButton(R.string.btn_delete) { _, _ -> onConfirm() }
            .setNegativeButton(R.string.btn_cancel, null)
            .show()
    }
}
