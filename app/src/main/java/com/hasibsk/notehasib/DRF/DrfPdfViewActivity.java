package com.hasibsk.notehasib.DRF;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityDrfPdfViewBinding;

public class DrfPdfViewActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityDrfPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDrfPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("web_django/01_course-syllabus_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("web_django/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("web_django/03_installing-python-optional-for-windows-users_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("web_django/04_installing-python-optional-for-mac-users_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("web_django/05_setting-up-a-project-in-vs-code_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("web_django/06_working-with-virtual-environments-on-your-local-machine_instructions.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("web_django/07_working-with-labs-in-this-course_instructions.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("web_django/10_additional-resources_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("web_django/11_additional-resources_venv.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("web_django/12_mvt-overview_instructions.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("web_django/13_app-structures_instructions.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("web_django/14_project-structure_instructions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("web_django/15_additional-resources_instructions.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("web_django/16_view-logic_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("web_django/17_url-namespacing-and-views_instructions.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("web_django/18_request-and-response-objects_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("web_django/19_handling-errors-in-views_instructions.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("web_django/20_parameters_instructions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("web_django/21_additional-resources_instructions.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("web_django/22_additional-resources_instructions.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("web_django/23_model-relationships_instructions.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView1.fromAsset("web_django/24_how-to-use-migrations_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("web_django/25_object-relationship-mapping-orm_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("web_django/26_additional-resources_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("web_django/27_django-fields_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("web_django/28_form-api_instructions.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("web_django/29_additional-resources_instructions-1.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("web_django/30_managing-users-in-django-admin_instructions.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("web_django/31_enforcing-permissions_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("web_django/32_additional-resources_instructions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("web_django/33_configuring-mysql-connection_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("web_django/34_additional-resources_instructions.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("web_django/35_additional-resources_macos-installation.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView1.fromAsset("web_django/36_additional-resources_windows-installation.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView1.fromAsset("web_django/37_template-examples_instructions.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView1.fromAsset("web_django/38_template-language-and-variable-interpolation_instructions.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView1.fromAsset("web_django/39_more-on-template-inheritance_instructions.pdf").load();
        }
        else if (position == 37) {
            binding.pdfView1.fromAsset("web_django/40_sub-classing-generic-views_instructions.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView1.fromAsset("web_django/41_additional-resources_instructions.pdf").load();
        }


        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


    }
}
