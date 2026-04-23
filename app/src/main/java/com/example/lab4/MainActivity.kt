package com.example.lab4

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePaddingRelative
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.lab4.databinding.ActivityMainBinding
import com.example.lab4.ui.MainViewModel
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var appBarConfiguration: AppBarConfiguration
    private val mainViewModel: MainViewModel by viewModels()
    private val bottomDestinationIds = setOf(
        R.id.homeFragment,
        R.id.cafesFragment,
        R.id.parksFragment,
        R.id.familyFragment,
        R.id.settingsFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        drawerLayout = binding.drawerLayout
        navigationView = binding.navigationView
        setSupportActionBar(binding.topAppBar)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.categoriesFragment,
                R.id.cafesFragment,
                R.id.restaurantsFragment,
                R.id.parksFragment,
                R.id.familyFragment,
                R.id.museumsFragment,
                R.id.aboutFragment,
                R.id.settingsFragment
            ),
            drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.bottomNavigation.setupWithNavController(navController)
        navigationView.setupWithNavController(navController)

        val isTablet = resources.getBoolean(R.bool.is_tablet)
        drawerLayout.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerOpened(drawerView: android.view.View) {
                mainViewModel.setDrawerOpen(true)
                updateMainContentOffset(isTablet, true)
            }

            override fun onDrawerClosed(drawerView: android.view.View) {
                mainViewModel.setDrawerOpen(false)
                updateMainContentOffset(isTablet, false)
            }
        })

        if (isTablet) {
            drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
            updateMainContentOffset(isTablet, mainViewModel.isDrawerOpen())
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomNavigation.isVisible = destination.id != R.id.recommendationDetailFragment
            if (destination.id in bottomDestinationIds) {
                mainViewModel.setSelectedBottomItem(destination.id)
            }
        }

        if (mainViewModel.isDrawerOpen() || (isTablet && savedInstanceState == null)) {
            binding.drawerLayout.post {
                binding.drawerLayout.openDrawer(GravityCompat.START)
                updateMainContentOffset(isTablet, true)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    private fun updateMainContentOffset(isTablet: Boolean, isDrawerOpen: Boolean) {
        val drawerWidth = if (isTablet && isDrawerOpen) resources.getDimensionPixelSize(R.dimen.drawer_width) else 0
        binding.mainContent.updatePaddingRelative(start = drawerWidth)
    }
}
