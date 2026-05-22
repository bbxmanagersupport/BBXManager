package com.beybladeX.app.ui.deck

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
import com.beybladeX.app.R
import com.beybladeX.app.data.Beyblade
import com.beybladeX.app.databinding.DialogCreateDeckBinding
import com.beybladeX.app.databinding.FragmentDeckBinding
import com.beybladeX.app.ui.deck.DeckViewModel.DeckDetail
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class DeckFragment : Fragment() {
    private var _binding: FragmentDeckBinding? = null
    private val binding get() = _binding!!
    private val vm: DeckViewModel by viewModels()
    private lateinit var adapter: DeckAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDeckBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = DeckAdapter(
            onEdit   = { showDeckDialog(it) },
            onDelete = { detail ->
                showDeleteConfirm(detail.deck.name) { vm.deleteDeck(detail.deck) }
            }
        )
        binding.deckRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.deckRecycler.adapter = adapter

        // Make each card clickable → navigate to detail
        adapter.onItemClick = { detail ->
            findNavController().navigate(
                R.id.action_deck_to_deck_detail,
                bundleOf("deckId" to detail.deck.id)
            )
        }

        viewLifecycleOwner.lifecycleScope.launch {
            vm.allDecks.collectLatest { decks ->
                adapter.submitList(decks)
                binding.deckEmptyText.isVisible = decks.isEmpty()
            }
        }

        binding.fabCreateDeck.setOnClickListener { showDeckDialog(null) }
    }

    /** Pass `existing` to pre-fill for edit, null to create new */
    private fun showDeckDialog(existing: DeckDetail?) {
        val beys = vm.myBeys.value
        if (beys.size < 3) {
            Snackbar.make(binding.root, getString(R.string.deck_need_more), Snackbar.LENGTH_LONG).show()
            return
        }

        val dialogBinding = DialogCreateDeckBinding.inflate(layoutInflater)

        fun beyAdapter() = object : ArrayAdapter<Beyblade>(
            requireContext(), android.R.layout.simple_spinner_item, beys
        ) {
            init { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
            override fun getView(pos: Int, recycled: View?, parent: ViewGroup) =
                (super.getView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
            override fun getDropDownView(pos: Int, recycled: View?, parent: ViewGroup) =
                (super.getDropDownView(pos, recycled, parent) as TextView).also { it.text = getItem(pos)?.name ?: "" }
        }

        dialogBinding.combo1Spinner.adapter = beyAdapter()
        dialogBinding.combo2Spinner.adapter = beyAdapter()
        dialogBinding.combo3Spinner.adapter = beyAdapter()

        if (existing != null) {
            // Edit: pre-fill
            dialogBinding.deckNameInput.setText(existing.deck.name)
            beys.indexOfFirst { it.id == existing.deck.bey1Id }.takeIf { it >= 0 }?.let { dialogBinding.combo1Spinner.setSelection(it) }
            beys.indexOfFirst { it.id == existing.deck.bey2Id }.takeIf { it >= 0 }?.let { dialogBinding.combo2Spinner.setSelection(it) }
            beys.indexOfFirst { it.id == existing.deck.bey3Id }.takeIf { it >= 0 }?.let { dialogBinding.combo3Spinner.setSelection(it) }
        } else {
            // Create: default selections
            if (beys.size > 1) dialogBinding.combo2Spinner.setSelection(1)
            if (beys.size > 2) dialogBinding.combo3Spinner.setSelection(2)
        }

        fun validate(): Boolean {
            val b1 = beys.getOrNull(dialogBinding.combo1Spinner.selectedItemPosition) ?: return false
            val b2 = beys.getOrNull(dialogBinding.combo2Spinner.selectedItemPosition) ?: return false
            val b3 = beys.getOrNull(dialogBinding.combo3Spinner.selectedItemPosition) ?: return false
            if (b1.id == b2.id || b1.id == b3.id || b2.id == b3.id) {
                dialogBinding.deckValidationText.text = getString(R.string.deck_validation_same)
                dialogBinding.deckValidationText.isVisible = true
                return false
            }
            val conflicts = vm.validateDeck(b1, b2, b3)
            if (conflicts.isNotEmpty()) {
                val names = conflicts.joinToString(", ") { id ->
                    id.split("_").drop(1).joinToString(" ") { w -> w.replaceFirstChar { it.uppercaseChar() } }
                }
                dialogBinding.deckValidationText.text = getString(R.string.deck_validation_conflict, names)
                dialogBinding.deckValidationText.isVisible = true
                return false
            }
            dialogBinding.deckValidationText.isVisible = false
            return true
        }

        val spinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) { validate() }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        dialogBinding.combo1Spinner.onItemSelectedListener = spinnerListener
        dialogBinding.combo2Spinner.onItemSelectedListener = spinnerListener
        dialogBinding.combo3Spinner.onItemSelectedListener = spinnerListener

        val titleRes = if (existing != null) R.string.deck_edit_title else R.string.deck_create_title
        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle(titleRes)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.btn_save, null)
            .setNegativeButton(R.string.btn_cancel, null)
            .create()

        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val name = dialogBinding.deckNameInput.text?.toString()?.trim()
            if (name.isNullOrBlank()) {
                dialogBinding.deckNameLayout.error = getString(R.string.deck_name_empty)
                return@setOnClickListener
            }
            dialogBinding.deckNameLayout.error = null
            if (!validate()) return@setOnClickListener
            val b1 = beys[dialogBinding.combo1Spinner.selectedItemPosition]
            val b2 = beys[dialogBinding.combo2Spinner.selectedItemPosition]
            val b3 = beys[dialogBinding.combo3Spinner.selectedItemPosition]
            if (existing != null) {
                vm.updateDeck(existing.deck.id, name, b1.id, b2.id, b3.id)
            } else {
                vm.saveDeck(name, b1.id, b2.id, b3.id)
            }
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
