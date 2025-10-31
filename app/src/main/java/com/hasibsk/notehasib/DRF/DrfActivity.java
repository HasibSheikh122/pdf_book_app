package com.hasibsk.notehasib.DRF;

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
import com.hasibsk.notehasib.databinding.ActivityDrfBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class DrfActivity extends AppCompatActivity {
    ActivityDrfBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Drf> list;
    DrfAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDrfBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(DrfActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(DrfActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(DrfActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(DrfActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(DrfActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(DrfActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Drf("Syllabus Instructions"));
        list.add(new Drf("How to be Successful"));
        list.add(new Drf("Installing Python Optional for Windows Users"));
        list.add(new Drf("Installing Python Optional for Mac Users"));
        list.add(new Drf("Setting up a Project in vs-code"));
        list.add(new Drf("Working with Virtual Environments on your local Machine"));
        list.add(new Drf("Working with labs in this Course"));
        list.add(new Drf("Additional Resources"));
        list.add(new Drf("Additional Resources venv"));

        list.add(new Drf("MVT Overview Instructions"));
        list.add(new Drf("App Structures Instructions"));
        list.add(new Drf("Project Structure Instructions"));
        list.add(new Drf("Additional Resources"));



        list.add(new Drf("View Logic Instructions"));
        list.add(new Drf("Url Namespacing and Views"));
        list.add(new Drf("Request and Response Objects"));
        list.add(new Drf("Handling errors in Views"));
        list.add(new Drf("Parameters Instructions"));
        list.add(new Drf("Additional Resources"));
        list.add(new Drf("Additional Resources"));

        list.add(new Drf("Model Relationships"));
        list.add(new Drf("How to use Migrations"));
        list.add(new Drf("Object Relationship Mapping ORM"));
        list.add(new Drf("Additional Resources"));
        list.add(new Drf("Django Fields Instructions"));
        list.add(new Drf("Form Api"));
        list.add(new Drf("Additional Resources"));


        list.add(new Drf("Managing Users in Django Admin"));
        list.add(new Drf("Enforcing Permissions"));
        list.add(new Drf("Additional Resources"));

        list.add(new Drf("Configuring Mysql Connection"));
        list.add(new Drf("Additional Resources"));
        list.add(new Drf("Additional Resources Macos"));
        list.add(new Drf("Additional Resources Windows"));

        list.add(new Drf("Template Examples"));
        list.add(new Drf("Template Language and Variable Interpolation"));
        list.add(new Drf("Template Inheritance"));
        list.add(new Drf("Sub Classing Generic Views"));
        list.add(new Drf("Additional Resources"));




        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new DrfAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
