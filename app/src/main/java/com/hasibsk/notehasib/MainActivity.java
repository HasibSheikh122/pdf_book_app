package com.hasibsk.notehasib;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.DRF.DrfActivity;
import com.hasibsk.notehasib.Database.DataActivity;
import com.hasibsk.notehasib.Native.NativeActivity;
import com.hasibsk.notehasib.React.ReactActivity;
import com.hasibsk.notehasib.android.AndroidActivity;
import com.hasibsk.notehasib.backend.BackendActivity;
import com.hasibsk.notehasib.django.DjangoActivity;
import com.hasibsk.notehasib.djangobackend.BackActivity;
import com.hasibsk.notehasib.english.EngActivity;
import com.hasibsk.notehasib.interviewdjango.InterActivity;
import com.hasibsk.notehasib.javascript.JavaScriptActivity;
import com.hasibsk.notehasib.kuet.KuetActivity;
import com.hasibsk.notehasib.matplotlib.MatplotlibActivity;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.numpy.NumpyActivity;
import com.hasibsk.notehasib.pandas.PandasActivity;
import com.hasibsk.notehasib.python.PythonActivity;
import com.hasibsk.notehasib.rowrec.Item;
import com.hasibsk.notehasib.rowrec.ItemAdapter;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    TextView pythonBtn, nodeBtn, djangoBtn, kuetBtn, pandasBtn, javaScript, numpyBtn, engButton, backEnd, django, djangoInterView, react, reactNative, boxPython, boxReact, boxReactNative, boxNumpy, boxPandas, boxMatplotlib, boxSeaborn, boxScipy, boxDjango, boxDjangoDrf, boxDjangoBackend, boxDjangoInterview, boxDjangoBackend2, boxDjangoFullStack, boxDjangoDatabase, boxAndroid;
    RecyclerView recyclerView;
    List<Item> itemList;
    ItemAdapter itemAdapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Adjust system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize buttons and RecyclerView
        pythonBtn = findViewById(R.id.pythonBtn);
        nodeBtn = findViewById(R.id.nodeBtn);
        recyclerView = findViewById(R.id.recyclerView);
        djangoBtn = findViewById(R.id.djangoBtn);
        kuetBtn = findViewById(R.id.kuetBtn);
        pandasBtn = findViewById(R.id.pandasBtn);
        javaScript = findViewById(R.id.javaScript);
        numpyBtn = findViewById(R.id.numpyBtn);
        backEnd = findViewById(R.id.backEnd);
        django = findViewById(R.id.django);
        djangoInterView = findViewById(R.id.djangoInterView);
        react = findViewById(R.id.react);
        reactNative = findViewById(R.id.reactNative);
        boxAndroid = findViewById(R.id.boxAndroid);
        engButton = findViewById(R.id.engBtn);


        //        Box Design here
        boxPython = findViewById(R.id.boxPython);
        boxNumpy = findViewById(R.id.boxNumpy);
        boxPandas = findViewById(R.id.boxPandas);
        boxMatplotlib = findViewById(R.id.boxMatplotlib);
        boxSeaborn = findViewById(R.id.boxSeaborn);
        boxScipy = findViewById(R.id.boxScipy);
        boxDjango = findViewById(R.id.boxDjango);
        boxDjangoDrf = findViewById(R.id.boxDjangoDrf);
        boxDjangoInterview = findViewById(R.id.boxDjangoInterview);
        boxDjangoBackend = findViewById(R.id.boxDjangoBackend);
        boxDjangoBackend2 = findViewById(R.id.boxDjangoBackend2);
        boxDjangoDatabase = findViewById(R.id.boxDjangoDatabase);
        boxDjangoFullStack = findViewById(R.id.boxDjangoFullStack);
        boxReact = findViewById(R.id.boxReact);
        boxReactNative = findViewById(R.id.boxReactNative);








        // Create and populate the item list
        itemList = new ArrayList<>();
        itemList.add(new Item("Python"));
        itemList.add(new Item("Node"));
        itemList.add(new Item("Web Development"));
        itemList.add(new Item("Numpy Solution"));
        itemList.add(new Item("Matplotlib"));
        itemList.add(new Item("Django DRF"));
        itemList.add(new Item("Django InterView"));
        itemList.add(new Item("Pandas"));
        itemList.add(new Item("MySql"));
        itemList.add(new Item("Android"));
        itemList.add(new Item("Java"));
        itemList.add(new Item("Kuet Note"));
        itemList.add(new Item("Tailwind Css"));
        itemList.add(new Item("Django Backend"));
        itemList.add(new Item("React"));
        itemList.add(new Item("React Native"));
        itemList.add(new Item("Django"));
        itemList.add(new Item("Spoken English"));

        // Initialize the adapter
        itemAdapter = new ItemAdapter(this, itemList);

        // Set up RecyclerView with GridLayoutManager (2 columns)
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(itemAdapter);

        // Button click listener for PythonActivity
        pythonBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PythonActivity.class);
            startActivity(intent);
        });
        nodeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NodeActivity.class);
            startActivity(intent);
        });
        djangoBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DjangoActivity.class);
            startActivity(intent);
        });
        kuetBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, KuetActivity.class);
            startActivity(intent);
        });
        pandasBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PandasActivity.class);
            startActivity(intent);
        });
        javaScript.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JavaScriptActivity.class);
            startActivity(intent);
        });
        numpyBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NumpyActivity.class);
            startActivity(intent);
        });
        backEnd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BackendActivity.class);
            startActivity(intent);
        });
        django.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DrfActivity.class);
            startActivity(intent);
        });
        djangoInterView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InterActivity.class);
            startActivity(intent);
        });

        reactNative.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NativeActivity.class);
            startActivity(intent);
        });
        react.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ReactActivity.class);
            startActivity(intent);
        });
        engButton.setOnClickListener( v -> {
            Intent intent = new Intent(MainActivity.this, EngActivity.class);
            startActivity(intent);
        });

//        Box Design

        boxPython.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PythonActivity.class);
            startActivity(intent);
        });

        boxNumpy.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NumpyActivity.class);
            startActivity(intent);
        });
        boxPandas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PandasActivity.class);
            startActivity(intent);
        });
        boxMatplotlib.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MatplotlibActivity.class);
            startActivity(intent);
        });
        boxSeaborn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MatplotlibActivity.class);
            startActivity(intent);
        });
        boxScipy.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MatplotlibActivity.class);
            startActivity(intent);
        });
        boxDjango.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DjangoActivity.class);
            startActivity(intent);
        });
        boxDjangoDrf.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DrfActivity.class);
            startActivity(intent);
        });
        boxDjangoInterview.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InterActivity.class);
            startActivity(intent);
        });
        boxDjangoBackend.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BackendActivity.class);
            startActivity(intent);
        });
        boxDjangoBackend2.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BackActivity.class);
            startActivity(intent);
        });
        boxDjangoDatabase.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DataActivity.class);
            startActivity(intent);
        });
        boxAndroid.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AndroidActivity.class);
            startActivity(intent);
        });




    }
}
