package com.hasibsk.notehasib.numpy;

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
import com.hasibsk.notehasib.databinding.ActivityNumpyBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class NumpyActivity extends AppCompatActivity {
    ActivityNumpyBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Numpy> list;
    NumpyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNumpyBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(NumpyActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(NumpyActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(NumpyActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(NumpyActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(NumpyActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(NumpyActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Numpy("Creating filled arrays"));
        list.add(new Numpy("Indexing, slicing, assigning"));
        list.add(new Numpy("Indexing functions"));
        list.add(new Numpy("Linear Algebra"));
        list.add(new Numpy("Manipulation functions"));
        list.add(new Numpy("Methods Part 1"));
        list.add(new Numpy("Methods Part 2"));
        list.add(new Numpy("Nd Array and Attributes"));
        list.add(new Numpy("NumPy x Lists"));
        list.add(new Numpy("Random numbers"));
        list.add(new Numpy("Saving and loading arrays"));
        list.add(new Numpy("Statistics"));
        list.add(new Numpy("Universal functions"));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new NumpyAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
