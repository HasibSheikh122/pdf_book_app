package com.hasibsk.notehasib.node;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityNodePdfViewBinding;

public class NodePdfViewActivity extends AppCompatActivity {
    ActivityNodePdfViewBinding binding;
    private String title;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNodePdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("1 -Top-200-Node-Interview-Question-pdf.pdf").load();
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
