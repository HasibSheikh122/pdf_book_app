package com.hasibsk.notehasib.kuet;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.hasibsk.notehasib.databinding.ActivityDjangoPdfViewBinding;

public class KuetPDFActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityDjangoPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDjangoPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("kuet_lecture_4_5.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("Python Programming and Basic Data Science_6.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("Steps to Install Visual Studio Code on Windows.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("Steps to Install PyCharm on Windows.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("pandas.pdf").load();
        } else if (position == 5) {
            binding.pdfView1.fromAsset("Pandas_pivot_table_advertising.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("Py02_Lect.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("General_Matplotlib_Lecture.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("Pandas_Eval_Query_ipynb.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("has25/P-6 Class 4.2 on 03.01.2025.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("has25/P-6 Class on Data Science on 14.12.2024.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("kuet/Lecture 4 (py-3).pdf").load();
        }


        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }
}
