package com.hasibsk.notehasib;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.databinding.ActivityPdfBinding;

public class PdfActivity extends AppCompatActivity {
    ActivityPdfBinding binding;
    private String title;
    private int position;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPdfBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("title");
        position = getIntent().getIntExtra("pos", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView.fromAsset("python_book.pdf").load();
        } else if (position == 1) {
            binding.pdfView.fromAsset("python_500.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView.fromAsset("1.1 control flow assignment.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView.fromAsset("1.2 control flow exercises.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView.fromAsset("1.3 control flow solutions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView.fromAsset("2.1 String Assignment.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView.fromAsset("python_programs.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView.fromAsset("3.1 List Assignment.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView.fromAsset("3.2 List Exercise Solutions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView.fromAsset("3.3 List Exercises.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView.fromAsset("4.1 Tuple Assignment.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView.fromAsset("4.2 Tuple Exercise solutions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView.fromAsset("4.3 Tuple Exercise.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView.fromAsset("5.1 Set  Exercise solutions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView.fromAsset("5.2 Set Assignment.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView.fromAsset("5.3 Set Exercise.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView.fromAsset("6.1 Dictionary Assignment.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView.fromAsset("6.2 Dictionary Exercise Solutions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView.fromAsset("6.3 Dictionary Exercise.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView.fromAsset("7.1 Functions  Assignment.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView.fromAsset("7.2 Functions  Exercise Solutions.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView.fromAsset("7.3 Functions  Exercise.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView.fromAsset("8.1 OOPS Assignment.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView.fromAsset("8.2 OOPS Exercise Solutions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView.fromAsset("8.3 OOPS Exercises.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView.fromAsset("9.1 Exception Handling Assignment.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView.fromAsset("9.2 Exception Handling Exercises solutions.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView.fromAsset("9.3 Exception Handling Exercises.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView.fromAsset("10.2 Numpy Array Assignment.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView.fromAsset("10.1 Numpy Array  Exercise Solutions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView.fromAsset("10.3 Numpy Array Exercise.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView.fromAsset("11.1 File Handling  Assignment.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView.fromAsset("11.2 File Handling Exercise Solutions.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView.fromAsset("11.3 File Handling Exercise.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView.fromAsset("12.1 Multi-threading Assignment.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView.fromAsset("12.2 Multi-threading Exercise solutions.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView.fromAsset("12.3 Multi-threading Exercise.pdf").load();
        }



        else if (position == 37) {
            binding.pdfView.fromAsset("13.1 Regular Expressions Assignment.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView.fromAsset("13.2 Regular Expressions Exercises solution.pdf").load();
        }
        else if (position == 39) {
            binding.pdfView.fromAsset("13.3 Regular Expressions Exercises.pdf").load();
        }

        else if (position == 40) {
            binding.pdfView.fromAsset("14.1 Date and Time Assignment.pdf").load();
        }
        else if (position == 41) {
            binding.pdfView.fromAsset("14.2 Date and Time Exercise solutions.pdf").load();
        }
        else if (position == 42) {
            binding.pdfView.fromAsset("14.3 Date and Time Exercise.pdf").load();
        }
        else if (position == 43) {
            binding.pdfView.fromAsset("15.1 Data Visualization Exercise and solutions.pdf").load();
        }
        else if (position == 44) {
            binding.pdfView.fromAsset("15.2 Data Visualization.pdf").load();
        }

//        Assignment Solution

        else if (position == 45) {
            binding.pdfView.fromAsset("python/1.1 control flow assignment solutions.pdf").load();
        }
        else if (position == 46) {
            binding.pdfView.fromAsset("python/1.2 Datatypes in python.pdf").load();
        }
        else if (position == 47) {
            binding.pdfView.fromAsset("python/1.3 Dictionary Assignment Solutions.pdf").load();
        }
        else if (position == 48) {
            binding.pdfView.fromAsset("python/1.4 Dictionary Exercise Solutions.pdf").load();
        }
        else if (position == 49) {
            binding.pdfView.fromAsset("python/1.5 Exception Handling Assignment solutions.pdf").load();
        }
        else if (position == 50) {
            binding.pdfView.fromAsset("python/1.6 File Handling Exercise Solutions.pdf").load();
        }
        else if (position == 51) {
            binding.pdfView.fromAsset("python/1.7 Functions  Exercise Solutions.pdf").load();
        }
        else if (position == 52) {
            binding.pdfView.fromAsset("python/1.8 List Assignment solutions.pdf").load();
        }
        else if (position == 53) {
            binding.pdfView.fromAsset("python/1.9 Multi-threading Exercise solutions.pdf").load();
        }
        else if (position == 54) {
            binding.pdfView.fromAsset("python/1.10 Numpy Array Assignment solutions.pdf").load();
        }
        else if (position == 55) {
            binding.pdfView.fromAsset("python/1.11 OOPS Assignment solutions.pdf").load();
        }
        else if (position == 56) {
            binding.pdfView.fromAsset("python/1.12 python interview question and answers.pdf").load();
        }
        else if (position == 57) {
            binding.pdfView.fromAsset("python/1.13 python Microsoft Certification Question Bank.pdf").load();
        }
        else if (position == 58) {
            binding.pdfView.fromAsset("python/1.14 Regular Expressions  Assignment Solutions.pdf").load();
        }
        else if (position == 59) {
            binding.pdfView.fromAsset("python/1.15 Set Assignment solutions.pdf").load();
        }
        else if (position == 60) {
            binding.pdfView.fromAsset("python/1.16 String Assignment solutions.pdf").load();
        }
        else if (position == 61) {
            binding.pdfView.fromAsset("python/1.17 Tuple Assignment solutions.pdf").load();
        }







        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


    }
}
