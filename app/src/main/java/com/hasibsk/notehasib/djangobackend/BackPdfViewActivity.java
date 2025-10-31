package com.hasibsk.notehasib.djangobackend;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityBackPdfViewBinding;
import com.hasibsk.notehasib.databinding.ActivityBackendPdfViewBinding;

public class BackPdfViewActivity extends AppCompatActivity {
    private String title;
    private int position;
    ActivityBackPdfViewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBackPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("backend2/01_course-syllabus-for-introduction-to-back-end-development_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("backend2/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("backend2/03_capstone-project-overview_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("backend2/04_http-examples_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("backend2/05_other-internet-protocols_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("backend2/06_knowledge-check-how-the-web-works_quiz.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("backend2/07_knowledge-check-the-web-and-the-internet_quiz.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("backend2/08_additional-resources_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("backend2/09_exercise-examine-a-web-page_instructions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("backend2/10_self-review-examine-a-page_quiz.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("backend2/11_different-types-of-selectors_instructions.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("backend2/12_simple-html-tags_instructions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("backend2/13_text-and-color-in-css_instructions.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("backend2/14_alignment-basics_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("backend2/15_knowledge-check-css-basics_quiz.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("backend2/16_additional-resources_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("backend2/17_knowledge-check-getting-started-with-html_quiz.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("backend2/18_additional-resources_instructions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("backend2/19_additional-resources_introduction.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("backend2/20_bootstrap_instructions.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("backend2/21_self-review-working-with-bootstrap-grid_quiz.pdf").load();
        }
        else if (position == 21) {
            binding.pdfView1.fromAsset("backend2/22_self-review-working-with-bootstrap-components_quiz.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("backend2/23_using-bootstrap-documentation_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("backend2/24_other-css-frameworks-and-libraries_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("backend2/25_additional-resources_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("backend2/26_case-study-why-did-facebook-engineers-create-react_instructions.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("backend2/27_case-study-why-did-facebook-engineers-create-react_jsx-in-depth.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("backend2/28_the-virtual-dom_instructions.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("backend2/29_react-and-complimentary-libraries_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("backend2/30_knowledge-check-introduction-to-react_quiz.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("backend2/31_additional-resources_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("backend2/32_knowledge-check-introduction-to-ui-frameworks-and-libraries_quiz.pdf").load();
        }


    }
}
