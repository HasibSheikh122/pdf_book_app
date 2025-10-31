package com.hasibsk.notehasib.pandas;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityNodePdfViewBinding;

public class PandasPDFActivity extends AppCompatActivity {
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
            binding.pdfView1.fromAsset("pandas/vertopal.com_01-Introduction to Pandas.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_02-Series.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_03-DataFrames.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_04-Missing Data.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_05-Groupby.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_06-Merging, Joining, and Concatenating.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_07-Operations.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_08-Data Input and Output.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_02-Series.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("pandas/vertopal.com_02-Series.pdf").load();
        }


        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


    }
}
