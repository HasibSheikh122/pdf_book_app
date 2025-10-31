package com.hasibsk.notehasib.numpy;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityNumpyPdfViewBinding;

public class NumpyPdfViewActivity extends AppCompatActivity {
    ActivityNumpyPdfViewBinding binding;
    private String title;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNumpyPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Creating filled arrays.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Indexing, slicing, assigning.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - Indexing functionsipynb.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Linear Algebra.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Manipulation functions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Methods [1].pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Methods[2].pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - ndarray and attributes.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - NumPy x Lists.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - Random numbers.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - Saving and loading arrays.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("numpy/Numpy Course - SOLVED exercises - Statistics.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("numpy/NumPy Course - SOLVED exercises - Universal functions.pdf").load();
        }

        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}
