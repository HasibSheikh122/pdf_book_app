package com.hasibsk.notehasib.javascript;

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
import com.hasibsk.notehasib.databinding.ActivityJavaScriptBinding;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.ArrayList;

public class JavaScriptActivity extends AppCompatActivity {
    ActivityJavaScriptBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Java> list;
    JavaAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityJavaScriptBinding.inflate(getLayoutInflater());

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
                    Intent intent = new Intent(JavaScriptActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(JavaScriptActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(JavaScriptActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(JavaScriptActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(JavaScriptActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(JavaScriptActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Java("JavaScript Bangla"));
        list.add(new Java("Html CSS JavaScript Book"));
        list.add(new Java("Introduction JavaScript"));
        list.add(new Java("HTML CSS JAVASCRIPT"));
        list.add(new Java("CSS Web Technology"));
        list.add(new Java("HTML-5 CSS-3 Web Technology"));
        list.add(new Java("HTML CSS KUET"));
        list.add(new Java("Introduction JavaScript KUET"));
        list.add(new Java("Introduction JavaScript KUET Part 2"));
        list.add(new Java("Introduction JavaScript JQuery"));
        list.add(new Java("Introduction JQuery"));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new JavaAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);


    }
}
