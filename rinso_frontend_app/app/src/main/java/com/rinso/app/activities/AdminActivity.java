package com.rinso.app.activities;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.rinso.app.R;
import com.rinso.app.fragments.AdminBookingsFragment;
import com.rinso.app.fragments.AdminHomeFragment;
import com.rinso.app.fragments.AdminScanFragment;

public class AdminActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_admin);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);

        // Load the default fragment
        loadFragment(new AdminHomeFragment());
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_admin, fragment)
                    .commit();
            return true;
        }
        return false;
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        int itemId = item.getItemId();
        if (itemId == R.id.navigation_admin_home) {
            fragment = new AdminHomeFragment();
        } else if (itemId == R.id.navigation_admin_bookings) {
            fragment = new AdminBookingsFragment();
        } else if (itemId == R.id.navigation_admin_scan) {
            fragment = new AdminScanFragment();
        } else if (itemId == R.id.navigation_admin_loyalty) {
            // fragment = new AdminLoyaltyFragment();
        } else if (itemId == R.id.navigation_admin_settings) {
            // fragment = new AdminSettingsFragment();
        }
        return loadFragment(fragment);
    }
}