package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import java.util.List;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class HomeActivity extends AppCompatActivity {

    private DrawerLayout drawer;
    private ViewPager2 viewPager;
    private NavigationView navView;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        db = new DBHelper(this);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        drawer = findViewById(R.id.drawerLayout);
        navView = findViewById(R.id.navView);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.nav_open, R.string.nav_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();


        viewPager = findViewById(R.id.viewPager);
        viewPager.setAdapter(new PagerAdapter(this));
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) ->
                tab.setText(position == 0 ? "All Modules" : "Favorites")).attach();

        SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                navView.setCheckedItem(position == 0 ? R.id.nav_home : R.id.nav_favorites);
                prefs.edit().putInt("last_tab", position).apply();
            }
        });

        // Reopen on the tab the user used last
        int savedTab = prefs.getInt("last_tab", 0);
        viewPager.setCurrentItem(savedTab, false);
        navView.setCheckedItem(savedTab == 0 ? R.id.nav_home : R.id.nav_favorites);

        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            boolean keepChecked = false;
            if (id == R.id.nav_home) {
                viewPager.setCurrentItem(0);
                keepChecked = true;
            } else if (id == R.id.nav_favorites) {
                viewPager.setCurrentItem(1);
                keepChecked = true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_browser) {
                startActivity(new Intent(this, BrowserActivity.class));
            } else if (id == R.id.nav_about) {
                showAbout();
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawer.closeDrawer(GravityCompat.START);
            return keepChecked;
        });


        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }


    public void refreshAll() {
        for (Fragment f : getSupportFragmentManager().getFragments()) {
            if (f instanceof ModuleListFragment) {
                ((ModuleListFragment) f).reload();
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add) {
            ModuleDialog.show(this, null, db, this::refreshAll);
            return true;
        } else if (id == R.id.action_refresh) {
            refreshAll();
            Toast.makeText(this, "Refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_sync) {
            syncFromWeb();
            return true;
        } else if (id == R.id.action_backup) {
            backupToCloud();
            return true;
        } else if (id == R.id.action_about) {
            showAbout();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
                .setTitle("About")
                .setMessage("Mobile Application Development\nAssignment 3\nJava + XML")
                .setPositiveButton("OK", null)
                .show();
    }
    private void syncFromWeb() {
        Toast.makeText(this, "Syncing...", Toast.LENGTH_SHORT).show();
        ApiService.fetchPosts(5, new ApiService.Callback() {
            @Override
            public void onSuccess(List<String[]> posts) {
                for (String[] p : posts) {
                    db.insert(p[0], p[1]);
                }
                getSharedPreferences("app_prefs", MODE_PRIVATE)
                        .edit().putLong("last_sync", System.currentTimeMillis()).apply();
                refreshAll();
                Toast.makeText(HomeActivity.this,
                        "Synced " + posts.size() + " items from web",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String message) {
                Toast.makeText(HomeActivity.this,
                        "Sync failed: " + message, Toast.LENGTH_LONG).show();
            }
        });
    }
    private void backupToCloud() {
        Toast.makeText(this, "Backing up...", Toast.LENGTH_SHORT).show();
        CloudService.backup(db.getAll(false), new CloudService.Callback() {
            @Override
            public void onSuccess(int count) {
                getSharedPreferences("app_prefs", MODE_PRIVATE)
                        .edit().putLong("last_backup", System.currentTimeMillis()).apply();
                Toast.makeText(HomeActivity.this,
                        "Backed up " + count + " items to cloud",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String message) {
                Toast.makeText(HomeActivity.this,
                        "Backup failed: " + message, Toast.LENGTH_LONG).show();
            }
        });
    }
    private void logout() {
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
        finish();
    }
}
