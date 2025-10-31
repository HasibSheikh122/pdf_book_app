package com.hasibsk.notehasib.android;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.navigation.NavigationView;
import com.hasibsk.notehasib.MainActivity;
import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityAndroidBinding;
import com.hasibsk.notehasib.django.Django;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class AndroidActivity extends AppCompatActivity {
    ActivityAndroidBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Hasib> list;
    AndroidAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAndroidBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        navigationView = (NavigationView) findViewById(R.id.navigationView);
        drawerLayout = (DrawerLayout) findViewById(R.id.drawerLayout);

        binding.menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)){
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            }
        });

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.homeNav){
                    Intent intent = new Intent(AndroidActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(AndroidActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(AndroidActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(AndroidActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(AndroidActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(AndroidActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });


        list = new ArrayList<>();
        list.add(new Hasib("Hasib RecyclerView"));
        list.add(new Hasib("250 InterView Question"));
        list.add(new Hasib("250 InterView Question"));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new AndroidAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
