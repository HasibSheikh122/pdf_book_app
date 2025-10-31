package com.hasibsk.notehasib.android;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityAndroidPdfViewBinding;

public class AndroidPdfViewActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityAndroidPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAndroidPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);


        if (position == 0){
            binding.pdfView1.fromAsset("android/RecyclarView.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("python_500.pdf").load();
        }

        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}
