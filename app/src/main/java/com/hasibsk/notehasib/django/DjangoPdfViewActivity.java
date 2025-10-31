package com.hasibsk.notehasib.django;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityDjangoPdfViewBinding;

public class DjangoPdfViewActivity extends AppCompatActivity {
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
            binding.pdfView1.fromAsset("djangoforbeginners-pdf.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("Django/03_course-syllabus_instructions (1).pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("Django/04_working-with-labs-and-exercises-in-this-course_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("Django/05_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("Django/01_http-methods-status-codes-and-response-types_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("Django/03_installing-vs-code_instructions.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("Django/04_setting-up-tools-and-environment_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("Django/05_optional-creating-a-django-project-steps-and-code_instructions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("Django/06_exercise-know-your-tools_instructions.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("Django/07_additional-resources_instructions.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("Django/08_authentication-versus-authorization_instructions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("Django/09_consequences-of-a-poorly-designed-api-project_instructions.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("Django/10_xml-and-json-response-types_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("Django/11_mock-apis_instructions.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("Django/12_different-types-of-routing-in-drf_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("Django/13_generic-views-and-viewsets-in-drf_instructions.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("Django/14_additional-resources_instructions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("Django/15_other-types-of-serializers-in-drf_instructions.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("Django/17_different-types-of-renderers_instructions.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("Django/16_additional-resources_instructions.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView1.fromAsset("Django/18_importance-of-data-validation_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("Django/19_data-sanitization_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("Django/20_more-on-filtering-and-pagination_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("Django/21_additional-resources_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("Django/22_api-throttling-for-class-based-views_instructions.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("Django/24_exercise-user-account-management_instructions.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("Django/23_additional-resources_instructions.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("Django/25_about-the-final-assessment_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("Django/26_project-structure-and-api-routes_instructions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 37) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 39) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 40) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 41) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }
        else if (position == 42) {
            binding.pdfView1.fromAsset("Django/02_good-routes-versus-bad-routes_instructions.pdf").load();
        }


        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });



    }
}
