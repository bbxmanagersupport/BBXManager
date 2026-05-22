package com.beybladeX.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.beybladeX.app.R
import com.beybladeX.app.data.BackupManager
import com.beybladeX.app.databinding.FragmentSettingsBinding
import com.beybladeX.app.ui.catalog.SyncState
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private lateinit var backupManager: BackupManager
    private val vm: SettingsViewModel by viewModels()

    // ── ActivityResult launchers (must be registered before onStart) ──────────

    private val createDocumentLauncher =
        registerForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
            if (uri == null) return@registerForActivityResult
            lifecycleScope.launch {
                backupManager.exportBackup(uri).fold(
                    onSuccess = { count ->
                        showSnackbar(getString(R.string.backup_success_export, count))
                    },
                    onFailure = { e ->
                        showSnackbar(getString(R.string.backup_error, e.message))
                    }
                )
            }
        }

    private val openDocumentLauncher =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri == null) return@registerForActivityResult
            lifecycleScope.launch {
                backupManager.importBackup(uri).fold(
                    onSuccess = { result ->
                        showSnackbar(getString(R.string.backup_success_import, result.parts, result.combos))
                    },
                    onFailure = { e ->
                        showSnackbar(getString(R.string.backup_error, e.message))
                    }
                )
            }
        }

    // ─────────────────────────────────────────────────────────────────────────

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        backupManager = BackupManager(requireActivity().application)

        val prefs = requireContext().getSharedPreferences("bbx_settings", 0)

        // --- Dark mode switch ---
        val isDark = prefs.getBoolean("dark_mode", true)
        binding.darkModeSwitch.isChecked = isDark
        binding.darkModeSwitch.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("dark_mode", checked).apply()
            AppCompatDelegate.setDefaultNightMode(
                if (checked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        // --- Language chips ---
        val lang = prefs.getString("language", "it") ?: "it"
        when (lang) {
            "en" -> binding.chipEn.isChecked = true
            else -> binding.chipIt.isChecked = true
        }
        binding.langGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            if (checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            val selectedLang = if (checkedIds[0] == binding.chipEn.id) "en" else "it"
            if (selectedLang == prefs.getString("language", "it")) return@setOnCheckedStateChangeListener
            prefs.edit().putString("language", selectedLang).apply()
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(selectedLang)
            )
        }

        // --- Backup: export ---
        binding.exportBtn.setOnClickListener {
            createDocumentLauncher.launch(backupManager.suggestFilename())
        }

        // --- Backup: import (confirm first) ---
        binding.importBtn.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.backup_confirm_title)
                .setMessage(R.string.backup_confirm_msg)
                .setPositiveButton(R.string.backup_confirm_ok) { _, _ ->
                    openDocumentLauncher.launch(arrayOf("application/json", "application/octet-stream", "*/*"))
                }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
        }

        // --- Info ---
        binding.infoCard.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.info_dialog_title)
                .setMessage(R.string.info_dialog_msg)
                .setPositiveButton(android.R.string.ok, null)
                .show()
        }

        // --- Force refresh ---
        binding.forceRefreshBtn.setOnClickListener { vm.forceRefresh() }

        viewLifecycleOwner.lifecycleScope.launch {
            var wasLoading = false
            vm.syncState.collectLatest { state ->
                val loading = state == SyncState.Loading
                binding.forceRefreshBtn.isEnabled = !loading
                binding.forceRefreshProgress.isVisible = loading
                binding.forceRefreshStatus.text = when (state) {
                    is SyncState.Loading -> getString(R.string.settings_force_refresh_loading)
                    else                 -> getString(R.string.settings_force_refresh_desc)
                }
                when (state) {
                    is SyncState.Idle -> {
                        if (wasLoading) showSnackbar(getString(R.string.settings_force_refresh_done))
                    }
                    is SyncState.Loading -> Unit
                    is SyncState.NoChanges -> {
                        showSnackbar(getString(R.string.no_new_parts))
                        vm.resetState()
                    }
                    is SyncState.Error -> {
                        showSnackbar(getString(R.string.backup_error, state.message))
                        vm.resetState()
                    }
                }
                wasLoading = loading
            }
        }
    }

    private fun showSnackbar(msg: String) {
        _binding?.let { Snackbar.make(it.root, msg, Snackbar.LENGTH_LONG).show() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

