package com.hasibsk.notehasib.interviewdjango;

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
import com.hasibsk.notehasib.databinding.ActivityInterBinding;
import com.hasibsk.notehasib.node.NodeActivity;

import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class InterActivity extends AppCompatActivity {
    ActivityInterBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Inter> list;
    InterAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInterBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(InterActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(InterActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(InterActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(InterActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(InterActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(InterActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Inter("Interview Instructions"));
        list.add(new Inter("How to be Successful"));
        list.add(new Inter("Additional Resources"));

        list.add(new Inter("Interviews Might You Expect"));
        list.add(new Inter("Pseudocode Instructions"));
        list.add(new Inter("Interview Tips"));
        list.add(new Inter("Testing Your Solution"));
        list.add(new Inter("Interview Quiz"));
        list.add(new Inter("Additional Resources"));

        list.add(new Inter("Working in Binary"));
        list.add(new Inter("Defining Solutions"));
        list.add(new Inter("Working with Time Complexity"));
        list.add(new Inter("Complexity Quiz"));
        list.add(new Inter("Space Complexity Quiz"));
        list.add(new Inter("Additional Resources1"));
        list.add(new Inter("Additional Resources2"));

        list.add(new Inter("Strings Instructions"));
        list.add(new Inter("Integers Instructions"));
        list.add(new Inter("Booleans Instructions"));
        list.add(new Inter("Arrays Instructions"));
        list.add(new Inter("Objects Instructions"));
        list.add(new Inter("Data Structures Quiz"));
        list.add(new Inter("Additional Resources Arrays"));
        list.add(new Inter("Additional Resources"));

        list.add(new Inter("Stacks and Queues in Different Programming Languages"));
        list.add(new Inter("Trees in Different Programming Languages"));
        list.add(new Inter("Lists and Sets in Different Programming Languages"));
        list.add(new Inter("Data Structures Quiz"));
        list.add(new Inter("Additional Resources Array"));
        list.add(new Inter("Csharp Additional Resources"));
        list.add(new Inter("Additional Resources"));

        list.add(new Inter("Hash tables in different Programming Languages"));
        list.add(new Inter("Heaps and Graphs in Different Programming-Languages"));
        list.add(new Inter("Data Structures Quiz"));
        list.add(new Inter("Additional Resources Heaps"));
        list.add(new Inter("Additional Resources"));

        list.add(new Inter("Time and Space Complexity in sorting Algorithms"));
        list.add(new Inter("Time and Space Complexity in search Algorithms"));
        list.add(new Inter("Sorting and Searching Quiz"));
        list.add(new Inter("Additional Resources"));




        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new InterAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);

    }
}
