package com.hasibsk.notehasib.Database;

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
import com.hasibsk.notehasib.databinding.ActivityDataBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class DataActivity extends AppCompatActivity {
    ActivityDataBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Data> list;
    DataAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(DataActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(DataActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(DataActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(DataActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(DataActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(DataActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Data("Introduction to databases"));
        list.add(new Data("How to be successful"));
        list.add(new Data("Tables Overview"));
        list.add(new Data("Database Structure Overview"));
        list.add(new Data("Common SQL Commands"));
        list.add(new Data("Database Evolution"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Relational Data example Charts"));
        list.add(new Data("Additional Resources"));

        list.add(new Data("Where Clause Uses"));
        list.add(new Data("Select Distinct Clause"));
        list.add(new Data("SQL Arithmetic Operator"));
        list.add(new Data("Ordering Sorting"));
        list.add(new Data("SQL Comparison Operator"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));

        list.add(new Data("Exploring Database Schema"));
        list.add(new Data("Building a Schema"));
        list.add(new Data("Relational Model"));
        list.add(new Data("Data Normalization"));
        list.add(new Data("Keys in Depth"));
        list.add(new Data("Entity Relationship Diagrams"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));
        list.add(new Data("Additional Resources"));





        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new DataAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
