package com.hasibsk.notehasib.english;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityEngPdfactivityBinding;

import java.lang.reflect.Method;

public class EngPDFActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityEngPdfactivityBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEngPdfactivityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);
        if (position == 0){
            binding.pdfView1.fromAsset("eng/Ghore_Boshe_Spoken_English_Munzereen_Shahid_Digital_Version_24th.pdf").load();
        }
        else if (position == 1) {
            binding.pdfView1.fromAsset("eng/shobar-jonno-vocabulary.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("eng/How to Greet Someone in English.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("eng/How to Introduce Yourself.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("eng/School Dialogues for Kids.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("eng/EnglishQuiz1.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("eng/EnglishQuiz2.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("eng/Card1.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("eng/Card2.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("eng/Card3.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("eng/Card4.pdf").load();
        }


       binding.back.setOnClickListener(v -> {
           onBackPressed();
       });





    }
}
