package com.hasibsk.notehasib.javascript;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityJavaScriptPdfBinding;

public class JavaScriptPdfActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityJavaScriptPdfBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityJavaScriptPdfBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("JavaScript_Bangla .pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("JavaScript_Html_CSS.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("javascript.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("web/CssHtmlJavaScript.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("web/CSS3-Web-Technology.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("web/HTML5-CSS3-Web-Technology.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("web/HTML-CSS.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("web/IICT 403- Introduction to JavaScript.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("web/Introduction to JavaScript (Class 2).pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("web/JavaScript_Slide_Nazim_12_02_2015.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("web/jQuery-w3schools-nazim.pdf").load();
        }

        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}
