package com.hasibsk.notehasib.django;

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
import com.hasibsk.notehasib.node.Node;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.node.NodeAdapter;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class DjangoActivity extends AppCompatActivity {
    ActivityDjangoBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Django> list;
    DjangoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDjangoBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(DjangoActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(DjangoActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(DjangoActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(DjangoActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(DjangoActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(DjangoActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });


        list = new ArrayList<>();
        list.add(new Django("Django for Beginners"));

        list.add(new Django("Introduction APIS"));
        list.add(new Django("Commands"));
        list.add(new Django("How to Success"));

        list.add(new Django("Methods Status codes and Response types"));
        list.add(new Django("Good Routes Versus Bad Routes"));
        list.add(new Django("Installing vs Code"));
        list.add(new Django("Setting up tools and environment"));
        list.add(new Django("Creating a Django Project"));
        list.add(new Django("Exercise know your Tools"));
        list.add(new Django("Additional Resources"));

        list.add(new Django("Authentication versus Authorization"));

        list.add(new Django("Consequences of a Poorly Designed Api Project"));
        list.add(new Django("Xml and Json Response Types"));
        list.add(new Django("Mock Apis"));

        list.add(new Django("Different types of Routing"));
        list.add(new Django("Generic views and ViewSets(drf)"));
        list.add(new Django("Additional Resources Instructions"));

        list.add(new Django("Types of Serializers(drf)"));
        list.add(new Django("Different Types Of Renderers"));
        list.add(new Django("Additional Resources"));

        list.add(new Django("Importance of Data Validation"));
        list.add(new Django("Data Sanitization"));
        list.add(new Django("Filtering and Pagination"));
        list.add(new Django("Additional Resources"));

        list.add(new Django("Api Throttling for Class Based Views"));
        list.add(new Django("Exercise User Account Management"));
        list.add(new Django("Additional Resources"));

        list.add(new Django("Final Assessment"));
        list.add(new Django("Commands"));
        list.add(new Django("Project Structure and Api Routes"));





        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new DjangoAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);

    }
}
