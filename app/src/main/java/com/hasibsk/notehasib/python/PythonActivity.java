package com.hasibsk.notehasib.python;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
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
import com.hasibsk.notehasib.EgdeActivity;
import com.hasibsk.notehasib.MainActivity;
import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityPythonBinding;
import com.hasibsk.notehasib.node.NodeActivity;

import java.util.ArrayList;

public class PythonActivity extends AppCompatActivity {
    ActivityPythonBinding binding;
    NavigationView navigationView;
    DrawerLayout drawerLayout;
    View header;
    ArrayList<Python> list;
    PdfAdapter adapter;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPythonBinding.inflate(getLayoutInflater());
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
                    Intent intent = new Intent(PythonActivity.this, MainActivity.class);
                    startActivity(intent);
                    Toast.makeText(PythonActivity.this, "Home Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (item.getItemId() == R.id.routineNav) {
                    Intent intent = new Intent(PythonActivity.this, EgdeActivity.class);
                    startActivity(intent);
                    Toast.makeText(PythonActivity.this, "Routine Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }

                else if (item.getItemId() == R.id.pythonNav) {
                    Intent intent = new Intent(PythonActivity.this, PythonActivity.class);
                    startActivity(intent);
                    Toast.makeText(PythonActivity.this, "Python Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                else if (item.getItemId() == R.id.nodeNav) {
                    Intent intent = new Intent(PythonActivity.this, NodeActivity.class);
                    startActivity(intent);
                    Toast.makeText(PythonActivity.this, "Node Clicked Successfully", Toast.LENGTH_SHORT).show();
                    drawerLayout.closeDrawer(GravityCompat.START);
                }
                return false;
            }
        });

        list = new ArrayList<>();
        list.add(new Python("Python Basics Book"));
        list.add(new Python("Python 500 Interview Question"));
        list.add(new Python("1.1 Python Control flow assignment"));
        list.add(new Python("1.2 Python Control flow exercises"));
        list.add(new Python("1.3 Python Control flow Solutions"));
        list.add(new Python("2.1 Python String Assignment"));
        list.add(new Python("2.2 Python String Solutions"));
        list.add(new Python("3.1 Python List Assignment"));
        list.add(new Python("3.2 Python List Exercise Solutions"));
        list.add(new Python("3.3 List Exercises"));
        list.add(new Python("4.1 Python Tuple Assignment"));
        list.add(new Python("4.2 Python Tuple Exercise Solutions"));
        list.add(new Python("4.2 Python Tuple Exercise"));
        list.add(new Python("5.1 Python Set Assignment"));
        list.add(new Python("5.2 Python set Exercise Solutions"));
        list.add(new Python("5.3 Python Set Exercise"));
        list.add(new Python("6.1 Python Dictionary Assignment"));
        list.add(new Python("6.2 Python Dictionary Exercise Solutions"));
        list.add(new Python("6.3 Python Dictionary Exercise"));
        list.add(new Python("7.1 Python Functions Assignment"));
        list.add(new Python("7.2 Python Functions Exercise Solutions"));
        list.add(new Python("7.3 Python Functions Exercise"));
        list.add(new Python("8.1 Python OOPS Assignment"));
        list.add(new Python("8.2 Python OOPS Exercise Solutions"));
        list.add(new Python("8.2 Python OOPS Exercise"));
        list.add(new Python("9.1 Python Exception Handling Assignment"));
        list.add(new Python("9.2 Python Exception Handling Exercise Solutions"));
        list.add(new Python("9.3 Python Exception Handling Exercise"));
        list.add(new Python("10.1 Python Numpy Array Assignment"));
        list.add(new Python("10.2 Python Numpy Array Exercise Solutions"));
        list.add(new Python("10.3 Python Numpy Array Exercise"));
        list.add(new Python("11.1 Python File Handling Assignment"));
        list.add(new Python("11.2 Python File Handling Exercise Solutions"));
        list.add(new Python("11.3 Python File Handling Exercise"));
        list.add(new Python("12.1 Python Multi-threading Assignment"));
        list.add(new Python("12.2 Python Multi-threading Exercise Solutions"));
        list.add(new Python("12.3 Python Multi-threading Exercise"));
        list.add(new Python("13.1 Python Regular Expressions Assignment"));
        list.add(new Python("13.2 Python  Regular Expressions Exercise Solutions"));
        list.add(new Python("13.3 Python  Regular Expressions Exercise"));
        list.add(new Python("14.1 Python Date and Time Assignment"));
        list.add(new Python("14.2 Python Date and Time Exercise Solutions"));
        list.add(new Python("14.3 Python Date and Time Exercise"));
        list.add(new Python("15.1 Python Data Visualization Exercise Solutions"));
        list.add(new Python("15.2 Python Data Visualization Exercise"));

        list.add(new Python("1.1 control flow assignment solutions"));
        list.add(new Python("1.2 Datatypes in python"));
        list.add(new Python("1.3 Dictionary Assignment Solutions"));
        list.add(new Python("1.4 Dictionary Exercise Solutions"));
        list.add(new Python("1.5 Exception Handling Assignment solutions"));
        list.add(new Python("1.6 File Handling Exercise Solutions"));
        list.add(new Python("1.7 Functions  Exercise Solutions"));
        list.add(new Python("1.8 List Assignment solutions"));
        list.add(new Python("1.9 Multi-threading Exercise solutions"));
        list.add(new Python("1.10 Numpy Array Assignment solutions"));
        list.add(new Python("1.11 OOPS Assignment solutions"));
        list.add(new Python("1.12 python interview question and answers"));
        list.add(new Python("1.13 python Microsoft Certification Question Bank"));
        list.add(new Python("1.14 Regular Expressions  Assignment Solutions"));
        list.add(new Python("1.15 Set Assignment solutions"));
        list.add(new Python("1.16 String Assignment solutions"));
        list.add(new Python("1.17 Tuple Assignment solutions"));
        list.add(new Python("1.17 Tuple Assignment solutions"));









        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(linearLayoutManager);
        adapter = new PdfAdapter(this, list);
        binding.rvCategory.setAdapter(adapter);




    }
}
