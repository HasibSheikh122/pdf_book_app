package com.hasibsk.notehasib.backend;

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
import com.hasibsk.notehasib.databinding.ActivityBackendBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class BackendActivity extends AppCompatActivity {
    ActivityBackendBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Backend> list;
    BackendAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBackendBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(BackendActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackendActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(BackendActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackendActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(BackendActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackendActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();

        list.add(new Backend("Syllabus Instruction"));
        list.add(new Backend("How to Success"));
        list.add(new Backend("Development Environment"));
        list.add(new Backend("Additional Resources"));


        list.add(new Backend("Version Control"));
        list.add(new Backend("Github Quiz"));
        list.add(new Backend("Setting Up The Repository"));
        list.add(new Backend("Django Set-up"));
        list.add(new Backend("Django Project"));
        list.add(new Backend("Django Project Quiz"));
        list.add(new Backend("Committing the project"));
        list.add(new Backend("Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("Django Routes"));
        list.add(new Backend("Static Routes"));
        list.add(new Backend("Static Content Routes Quiz"));
        list.add(new Backend("Push your Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("Django Database Configuration and Models"));
        list.add(new Backend("Mysql Connection"));
        list.add(new Backend("Mysql Connection Quiz"));
        list.add(new Backend("Models Instructions"));
        list.add(new Backend("The Models Quiz"));
        list.add(new Backend("Your Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("Django Rest Framework"));
        list.add(new Backend("Menu Api"));
        list.add(new Backend("Menu Quiz"));
        list.add(new Backend("Table Booking Api"));
        list.add(new Backend("Table Booking Api Quiz"));
        list.add(new Backend("Push your Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("User Authentication"));
        list.add(new Backend("The Registration Page"));
        list.add(new Backend("User registration Quiz"));
        list.add(new Backend("Table Booking Api"));
        list.add(new Backend("The Table Booking Api Quiz"));
        list.add(new Backend("Push your Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("Unit Testing"));
        list.add(new Backend("Adding Unit Tests Exercise"));
        list.add(new Backend("Unit Tests Quiz"));
        list.add(new Backend("Testing Your Api"));
        list.add(new Backend("Testing the Api using Insomnia"));
        list.add(new Backend("Api Using Insomnia Quiz"));
        list.add(new Backend("Push Your Commits Quiz"));
        list.add(new Backend("Knowledge Check Quiz"));
        list.add(new Backend("Additional Resources"));

        list.add(new Backend("Final Project Assessment"));
        list.add(new Backend("Submit the Project Quiz"));
        list.add(new Backend("Web Application Peer Assignment"));











        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new BackendAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);

    }
}
