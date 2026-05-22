package com.beybladeX.app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.beybladeX.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfig: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHost.navController

        // Top-level destinations: no back arrow, bottom nav highlights
        appBarConfig = AppBarConfiguration(setOf(
            R.id.catalogFragment, R.id.myPartsFragment, R.id.builderFragment, R.id.deckFragment, R.id.settingsFragment
        ))

        // Connect toolbar: shows ← back arrow on sub-screens (detail pages)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        setupActionBarWithNavController(navController, appBarConfig)

        binding.bottomNav.setupWithNavController(navController)

        // Prefer popping back to an existing instance rather than navigating fresh.
        // This ensures pressing "Costruisci" from the combo detail goes BACK to the
        // existing builder (preserving spinner state) instead of creating a new one.
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (!navController.popBackStack(item.itemId, false)) {
                NavigationUI.onNavDestinationSelected(item, navController)
            }
            true
        }
    }

    override fun onSupportNavigateUp(): Boolean =
        NavigationUI.navigateUp(navController, appBarConfig) || super.onSupportNavigateUp()
}
