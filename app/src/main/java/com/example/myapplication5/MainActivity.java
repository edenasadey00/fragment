package com.example.myapplication5;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    Fragment fragmentHome;
    Fragment fragmentFirst;
    Fragment fragmentSecond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize fragments
        fragmentHome = new FragmentHome();
        fragmentFirst = new FragmentFirst();
        fragmentSecond = new FragmentSecond();

        // Load the default fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragmentHome)
                .commit();

        BottomNavigationView bottomNav = findViewById(R.id.navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.menuHome) {
                selectedFragment = fragmentHome;
            } else if (itemId == R.id.menuFirst) {
                selectedFragment = fragmentFirst;
            } else if (itemId == R.id.menuSecond) {
                selectedFragment = fragmentSecond;
            }

            if (selectedFragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
                return true;
            }

            return false;
        });
    }
}
