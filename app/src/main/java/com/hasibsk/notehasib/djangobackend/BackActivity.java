package com.hasibsk.notehasib.djangobackend;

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
import com.hasibsk.notehasib.databinding.ActivityBackBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class BackActivity extends AppCompatActivity {
    ActivityBackBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Back> list;
    BackAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBackBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(BackActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(BackActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(BackActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(BackActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Back("Introduction to Backend"));
        list.add(new Back("How to Success"));
        list.add(new Back("Capstone Project Overview"));

        list.add(new Back("Http Example"));
        list.add(new Back("Internet Protocols"));
        list.add(new Back("Web Work Quiz"));
        list.add(new Back("Web and Internet Quiz"));
        list.add(new Back("Additional Resources"));
        list.add(new Back("Web Page"));
        list.add(new Back("Examine a page Quiz"));

        list.add(new Back("Different type of Selectors"));
        list.add(new Back("Simple Html Tags"));
        list.add(new Back("Test and Color in CSS"));
        list.add(new Back("Alignment Basics"));
        list.add(new Back("CSS Quiz"));
        list.add(new Back("Additional Resources"));
        list.add(new Back("HTML Quiz"));
        list.add(new Back("Additional Resources"));
        list.add(new Back("Additional Resources"));

        list.add(new Back("Bootstrap"));
        list.add(new Back("Bootstrap Grid Quiz"));
        list.add(new Back("Bootstrap Components Quiz"));
        list.add(new Back("Bootstrap Documentation"));
        list.add(new Back("Css Frameworks and Libraries"));
        list.add(new Back("Additional Resources"));

        list.add(new Back("Facebook Engineers Create React"));
        list.add(new Back("Facebook Engineers Create React JSX in depth"));
        list.add(new Back("Virtual DOM"));
        list.add(new Back("React and Complimentary Libraries"));
        list.add(new Back("React Quiz"));
        list.add(new Back("Additional Resources"));
        list.add(new Back("Introduction to UI Frameworks and Libraries Quiz"));




        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new BackAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);

    }
}
