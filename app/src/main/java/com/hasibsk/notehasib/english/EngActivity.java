package com.hasibsk.notehasib.english;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.navigation.NavigationView;
import com.hasibsk.notehasib.MainActivity;
import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityDjangoBinding;
import com.hasibsk.notehasib.databinding.ActivityEngBinding;
import com.hasibsk.notehasib.django.DjangoActivity;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class EngActivity extends AppCompatActivity {
    ActivityEngBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Eng> list;
    EngAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEngBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(EngActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(EngActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(EngActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(EngActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(EngActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(EngActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Eng("ঘরে বরে Spoken English"));
        list.add(new Eng("Vocabulary মুনেজিরন শহীদ"));
        list.add(new Eng("How to Greet Someone in English"));
        list.add(new Eng("How to Introduce Yourself"));
        list.add(new Eng("School Dialogues for Kids"));
        list.add(new Eng("Kids Spoken English Quiz 1"));
        list.add(new Eng("Kids Spoken English Quiz 2"));
        list.add(new Eng("Card One"));
        list.add(new Eng("Card Two"));
        list.add(new Eng("Card Three"));
        list.add(new Eng("Card Four"));


        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new EngAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);

    }
}
