package com.hasibsk.notehasib.backend;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityBackendPdfViewBinding;

public class BackendPdfViewActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityBackendPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBackendPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("backend/01_course-syllabus_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("backend/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("backend/03_checking-your-development-environment_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("backend/04_additional-resources_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("backend/05_recap-version-control_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("backend/06_readiness-check-did-you-set-up-the-git-repository_quiz.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("backend/07_exercise-setting-up-the-repository_instructions.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("backend/08_recap-django-set-up_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("backend/09_exercise-setting-up-the-django-project_instructions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("backend/10_readiness-check-did-you-set-up-the-django-project_quiz.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("backend/11_exercise-committing-the-project_instructions.pdf").load();
        }else if (position == 11) {
            binding.pdfView1.fromAsset("backend/12_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }else if (position == 12) {
            binding.pdfView1.fromAsset("backend/13_knowledge-check_quiz.pdf").load();
        }else if (position == 13) {
            binding.pdfView1.fromAsset("backend/14_additional-resources_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("backend/15_recap-django-routes_instructions.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("backend/16_exercise-setting-up-the-static-routes_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("backend/17_readiness-check-did-you-set-up-the-static-content-routes_quiz.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("backend/18_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("backend/19_knowledge-check_quiz.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("backend/20_additional-resources_instructions.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("backend/21_recap-django-database-configuration-and-models_instructions.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView1.fromAsset("backend/22_exercise-setting-up-the-mysql-connection_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("backend/23_readiness-check-did-you-set-up-the-mysql-connection_quiz.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("backend/24_exercise-setting-up-the-models_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("backend/25_readiness-check-did-you-set-up-the-models_quiz.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("backend/26_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("backend/27_knowledge-check_quiz.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("backend/28_additional-resources_instructions.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("backend/29_recap-django-rest-framework_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("backend/30_exercise-set-up-the-menu-api_instructions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("backend/31_readiness-check-did-you-set-up-the-api-for-the-food-menu_quiz.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("backend/32_exercise-set-up-the-table-booking-api_instructions.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("backend/33_readiness-check-did-you-set-up-the-table-booking-api_quiz.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView1.fromAsset("backend/34_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView1.fromAsset("backend/35_knowledge-check_quiz.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView1.fromAsset("backend/36_additional-resources_instructions.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView1.fromAsset("backend/37_recap-user-authentication_instructions.pdf").load();
        }
        else if (position == 37) {
            binding.pdfView1.fromAsset("backend/38_exercise-add-the-registration-page_instructions.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView1.fromAsset("backend/39_readiness-check-did-you-set-up-user-registration_quiz.pdf").load();
        }
        else if (position == 39) {
            binding.pdfView1.fromAsset("backend/40_exercise-securing-the-table-booking-api_instructions.pdf").load();
        }
        else if (position == 40) {
            binding.pdfView1.fromAsset("backend/41_readiness-check-did-you-secure-the-table-booking-api_quiz.pdf").load();
        }
        else if (position == 41) {
            binding.pdfView1.fromAsset("backend/42_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }
        else if (position == 42) {
            binding.pdfView1.fromAsset("backend/43_knowledge-check_quiz.pdf").load();
        }
        else if (position == 43) {
            binding.pdfView1.fromAsset("backend/44_additional-resources_instructions.pdf").load();
        }
        else if (position == 44) {
            binding.pdfView1.fromAsset("backend/45_recap-unit-testing_instructions.pdf").load();
        }
        else if (position == 45) {
            binding.pdfView1.fromAsset("backend/46_exercise-adding-unit-tests_instructions.pdf").load();
        }
        else if (position == 46) {
            binding.pdfView1.fromAsset("backend/47_readiness-check-did-you-add-unit-tests_quiz.pdf").load();
        }
        else if (position == 47) {
            binding.pdfView1.fromAsset("backend/48_recap-testing-your-api_instructions.pdf").load();
        }
        else if (position == 48) {
            binding.pdfView1.fromAsset("backend/49_exercise-testing-the-api-using-insomnia_instructions.pdf").load();
        }
        else if (position == 49) {
            binding.pdfView1.fromAsset("backend/50_readiness-check-did-you-test-the-api-using-insomnia_quiz.pdf").load();
        }
        else if (position == 50) {
            binding.pdfView1.fromAsset("backend/51_readiness-check-did-you-push-your-commits_quiz.pdf").load();
        }
        else if (position == 51) {
            binding.pdfView1.fromAsset("backend/52_knowledge-check_quiz.pdf").load();
        }
        else if (position == 52) {
            binding.pdfView1.fromAsset("backend/53_additional-resources_instructions.pdf").load();
        }
        else if (position == 53) {
            binding.pdfView1.fromAsset("backend/54_about-the-final-project-assessment_instructions.pdf").load();
        }
        else if (position == 54) {
            binding.pdfView1.fromAsset("backend/55_readiness-check-prepare-to-submit-the-project_quiz.pdf").load();
        }
        else if (position == 55) {
            binding.pdfView1.fromAsset("backend/56_little-lemon-web-application_peer_assignment_instructions.pdf").load();
        }







        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}
