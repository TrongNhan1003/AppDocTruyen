package com.example.appdoctruyen.View;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.appdoctruyen.View.Fragment.HomeFragment;
import com.example.appdoctruyen.View.Fragment.PersonFragment;
import com.example.appdoctruyen.R;
import com.example.appdoctruyen.View.Fragment.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;
import androidx.appcompat.widget.SearchView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;
    private SearchView searchView;
    private String displayedUsername; // Store displayed username

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        searchView = findViewById(R.id.searchView);

        // Get username from LoginActivity if available
        displayedUsername = getIntent().getStringExtra("username");

        // Set listener for bottom navigation view
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        // Display HomeFragment
                        loadFragment(new HomeFragment());
                        return true;

                    case R.id.navigation_settings:
                        // Display SettingFragment
                        loadFragment(new SearchFragment());
                        return true;

                    case R.id.navigation_person:
                        // Display PersonFragment with username
                        loadPersonFragment();
                        return true;
                }
                return false;
            }
        });

        // Load the default fragment
        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        }

        // Set listener for search view
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Handle search query submission
                performSearch(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Handle search query text change
                performSearch(newText);
                return true;
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    private void loadPersonFragment() {
        // Display PersonFragment with username
        PersonFragment personFragment = new PersonFragment();
        Bundle args = new Bundle();
        args.putString("username", displayedUsername);
        personFragment.setArguments(args);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, personFragment)
                .commit();
    }

    private void performSearch(String query) {

        Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
    }

}
