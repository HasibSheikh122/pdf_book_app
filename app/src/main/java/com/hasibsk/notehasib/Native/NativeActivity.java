package com.hasibsk.notehasib.Native;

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
import com.hasibsk.notehasib.databinding.ActivityNativeBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class NativeActivity extends AppCompatActivity {
    ActivityNativeBinding binding;
    NavigationView navigationView1;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Native> list;
    NativeAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNativeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        navigationView1 = (NavigationView) findViewById(R.id.navigationView);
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

        navigationView1.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.homeNav){
                    Intent intent = new Intent(NativeActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(NativeActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(NativeActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(NativeActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(NativeActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(NativeActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Native("Course Syllabus"));
        list.add(new Native("How to Success"));
        list.add(new Native("Additional Resources"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Benefits of React Native"));
        list.add(new Native("Building React Native Apps with Expo"));
        list.add(new Native("React Native Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring Building a Component"));
        list.add(new Native("Exercise your first React Native Component"));
        list.add(new Native("React Native Component Quiz"));
        list.add(new Native("Knowledge check React Native"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Explore the View and Text Components"));
        list.add(new Native("Build a React Native Screen"));
        list.add(new Native("Build a React Native Screen Quiz"));
        list.add(new Native("Explore the Scrollview Component"));
        list.add(new Native("Build a Scrollable Component"));
        list.add(new Native("Scrollable Component Quiz"));
        list.add(new Native("Views text and Scrollable Components Quiz"));
        list.add(new Native("Additional Resources"));


        list.add(new Native("Styling using Stylesheet"));
        list.add(new Native("Style a Component"));
        list.add(new Native("Review style a Component Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Flat list Component"));
        list.add(new Native("Render a Large list using flatlist"));
        list.add(new Native("Render a Large list using flatlist Quiz"));
        list.add(new Native("Render Large Lists with flatlist Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Explore the Sectionlist Component"));
        list.add(new Native("Render a Large list using Sectionlist"));
        list.add(new Native("Render a Large list using Sectionlist Quiz"));
        list.add(new Native("Render Large lists with sectionlist Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Textinput Component and Its Features"));
        list.add(new Native("Create a Textinput Component"));
        list.add(new Native("Create a Textinput Component Quiz"));
        list.add(new Native("Tips and Tricks to Handle the Virtual Keyboard"));
        list.add(new Native("Check Accept user Input Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Common props of Textinput Component"));
        list.add(new Native("Create a Login Page"));
        list.add(new Native("Create a Login Page Quiz"));
        list.add(new Native("Textinput Methods"));
        list.add(new Native("Props and Methods in Textinput Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring Pressable Instructions"));
        list.add(new Native("Create a Clickable text Area with Pressable"));
        list.add(new Native("Create a Clickable text Area with Pressable Quiz"));
        list.add(new Native("Check Pressable Component Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring the Image Component"));
        list.add(new Native("Exploring Props to the Image Component"));
        list.add(new Native("Displaying Images in your App"));
        list.add(new Native("Displaying Images in your app Quiz"));
        list.add(new Native("Knowledge check Images in React Native Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring the Usecolorscheme hook"));
        list.add(new Native("Explore the Usewindowdimensions hook"));
        list.add(new Native("Exploring other community Hooks"));
        list.add(new Native("Exercise Hooks in React Native"));
        list.add(new Native("Hooks in React Native Quiz"));
        list.add(new Native("Hooks in React Native Quiz"));
        list.add(new Native("Additional Resources"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Installation and setup of React Navigation"));
        list.add(new Native("Creating and Configuring Native stack Navigator"));
        list.add(new Native("Exercise set up Routes"));
        list.add(new Native("Passing props to Screen"));
        list.add(new Native("Set up Routes Quiz"));
        list.add(new Native("Check Introduction to React Navigation Quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("navigating-to-a-screen"));
        list.add(new Native("exercise-moving-between-screens"));
        list.add(new Native("self-review-moving-between-screens_quiz"));
        list.add(new Native("moving-between-screens_quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring-tab-navigation"));
        list.add(new Native("configure-tab-navigation_"));
        list.add(new Native("configure-tab-navigation_quiz"));
        list.add(new Native("tab-navigation_quiz"));
        list.add(new Native("Additional Resources"));

        list.add(new Native("Exploring Drawer Navigation"));
        list.add(new Native("Drawer Navigation"));
        list.add(new Native("Configure Drawer Navigation Quiz"));
        list.add(new Native("Drawer Navigation Quiz"));
        list.add(new Native("Additional Resources"));







        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new NativeAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
