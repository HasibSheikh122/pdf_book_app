package com.hasibsk.notehasib.Database;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityDataPdfViewBinding;

public class DataPdfViewActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityDataPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDataPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("data/07_course-syllabus-introduction-to-databases_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("data/09_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("data/01_tables-overview_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("data/02_database-structure-overview_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("data/03_common-sql-commands_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("data/10_database-evolution_instructions.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("data/04_additional-resources_instructions.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("data/05_additional-resources_instructions-1.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("data/06_additional-resources_instructions-1-2.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("data/08_relational-data-example-charts_instructions.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("data/11_additional-resources_History.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("data/12_where-clause-uses_instructions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("data/13_select-distinct-clause-in-use_instructions.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("data/14_sql-arithmetic-operator-examples_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("data/15_types-of-ordering-sorting_instructions.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("data/16_sql-comparison-operator-examples_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("data/17_additional-resources_instructions.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("data/18_additional-resources_sql-operators.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("data/19_additional-resources_instructions.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("data/20_additional-resources_sql-operators.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("data/21_exploring-database-schema_instructions.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView1.fromAsset("data/22_building-a-schema_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("data/23_relational-model_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("data/24_data-normalization_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("data/25_keys-in-depth_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("data/26_entity-relationship-diagrams-erd_instructions.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("data/27_additional-resources_instructions.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("data/28_additional-resources_instructions.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("data/29_additional-resources_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("data/02_database-structure-overview_instructions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("data/02_database-structure-overview_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("data/02_database-structure-overview_instructions.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("data/02_database-structure-overview_instructions.pdf").load();
        }


    }
}
