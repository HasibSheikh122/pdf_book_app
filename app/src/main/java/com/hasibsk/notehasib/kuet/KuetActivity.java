package com.hasibsk.notehasib.kuet;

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
import com.hasibsk.notehasib.databinding.ActivityDjangoBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class KuetActivity extends AppCompatActivity {
    ActivityDjangoBinding binding;
    NavigationView navigationView1;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Kuet> list;
    KuetAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDjangoBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(KuetActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(KuetActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(KuetActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(KuetActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(KuetActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(KuetActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });


        list = new ArrayList<>();
        list.add(new Kuet("Kuet 4-5 lecture "));
        list.add(new Kuet("Python programming and Basic Data Science 6"));
        list.add(new Kuet("Visual Studio Install"));
        list.add(new Kuet("Pycharm Studio Install"));
        list.add(new Kuet("Pandas Lecture1"));
        list.add(new Kuet("Pandas_pivot_table"));
        list.add(new Kuet("Function in Python"));
        list.add(new Kuet("General Matplotlib"));
        list.add(new Kuet("Pandas Eval Function"));
        list.add(new Kuet("Python Programming and Basic Data Science part1"));
        list.add(new Kuet("Python Programming and Basic Data Science part2"));
        list.add(new Kuet("Python OOP"));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new KuetAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
