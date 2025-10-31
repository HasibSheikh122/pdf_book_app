package com.hasibsk.notehasib.React;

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
import com.hasibsk.notehasib.databinding.ActivityReactBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class ReactActivity extends AppCompatActivity {
    ActivityReactBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<React> list;
    ReactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReactBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(ReactActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(ReactActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(ReactActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(ReactActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(ReactActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(ReactActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new React("React Basics Instructions"));
        list.add(new React("How to success"));
        list.add(new React("Before you Learn React"));
        list.add(new React("JavaScript Modules Import Exports"));
        list.add(new React("Working with Labs in this Course"));
        list.add(new React("Additional Reading Instructions"));
        list.add(new React("React Project in Vs-code"));


        list.add(new React("Transpiling JSX"));
        list.add(new React("Solution your first Component"));
        list.add(new React("First Component Quiz"));
        list.add(new React("Customizing the Project"));
        list.add(new React("Creating and Importing Components Quiz"));
        list.add(new React("Creating and Importing Components"));
        list.add(new React("React Components and Where they Live Quiz"));
        list.add(new React("Additional Reading Instructions"));

        list.add(new React("Dissecting Props"));
        list.add(new React("Solution Passing Props"));
        list.add(new React("Review Passing Props Quiz"));
        list.add(new React("Props and Children"));
        list.add(new React("Styling JSX Elements"));
        list.add(new React("JSX Syntax and the Arrow Function"));
        list.add(new React("Ternary Operators and Functions in JSX"));
        list.add(new React("Expressions as Props"));
        list.add(new React("Solution Multiple Components"));
        list.add(new React("Review Multiple Components Quiz"));
        list.add(new React("Additional Reading Instructions Props"));
        list.add(new React("Additional Reading Instructions Style"));
        list.add(new React("Additional Reading Instructions"));
        list.add(new React("Additional Reading Instructions"));
        list.add(new React("Additional Reading Instructions JSX"));

        list.add(new React("Eventful Issues"));
        list.add(new React("Events and Errors Quiz"));
        list.add(new React("Event Handling and Embedded Expressions"));
        list.add(new React("Solution Dynamic Events"));
        list.add(new React("Review Dynamic Events Quiz"));
        list.add(new React("Dynamic Events and how to handle them Quiz"));
        list.add(new React("Additional Resources Events"));
        list.add(new React("Additional Resources Events Faq-Functions"));
        list.add(new React("Additional Resources Events Events"));
        list.add(new React("Additional Resources Events"));
        list.add(new React("Additional Resources Events JSX"));

        list.add(new React("Data Flow in React"));
        list.add(new React("Knowledge check data flow Quiz"));
        list.add(new React("Using Hooks"));
        list.add(new React("Knowledge check state the concept Quiz"));
        list.add(new React("Prop Drilling"));
        list.add(new React("Knowledge check passing state Quiz"));
        list.add(new React("Additional Resources Faq State"));
        list.add(new React("Additional Resources"));
        list.add(new React("Additional Resources Optimizing Performance"));
        list.add(new React("Additional Resources State and Lifecycle"));
        list.add(new React("Additional Resources Thinking in React"));
        list.add(new React("Additional Resources Update on async Rendering"));

        list.add(new React("Navigation"));
        list.add(new React("Creating a Route"));
        list.add(new React("Review Creating a route Quiz"));
        list.add(new React("Knowledge check navigation quiz"));
        list.add(new React("Applying Conditional Rendering"));
        list.add(new React("Conditional Components"));
        list.add(new React("Conditional Updates Quiz"));
        list.add(new React("Additional Resources"));

        list.add(new React("Bundling Assets"));
        list.add(new React("Displaying Images"));
        list.add(new React("Displaying Images Quiz"));
        list.add(new React("Media Packages"));
        list.add(new React("Song Selection"));
        list.add(new React("Review song selection Quiz"));
        list.add(new React("Additional Resources"));

        list.add(new React("Resources"));
        list.add(new React("Graded Assessment Calculator App"));
        list.add(new React("Build a calculator app peer Assignment"));










        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new ReactAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);



    }
}
