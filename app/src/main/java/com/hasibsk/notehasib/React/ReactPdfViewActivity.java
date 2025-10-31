package com.hasibsk.notehasib.React;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityReactPdfViewBinding;

public class ReactPdfViewActivity extends AppCompatActivity {
    ActivityReactPdfViewBinding binding;
    private String title;
    private int position;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReactPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("react/01_course-syllabus-for-react-basics_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("react/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("react/03_before-you-learn-react_instructions.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("react/04_javascript-modules-imports-exports_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("react/05_working-with-labs-in-this-course_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("react/06_additional-reading_instructions.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("react/07_setting-up-a-react-project-in-vs-code-optional_instructions.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("react/08_transpiling-jsx_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("react/09_solution-your-first-component_instructions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("react/10_self-review-your-first-component_quiz.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("react/11_customizing-the-project_instructions.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("react/12_self-review-creating-and-importing-components_quiz.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("react/13_solution-creating-and-importing-components_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("react/14_knowledge-check-react-components-and-where-they-live_quiz.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("react/15_additional-resources-for-react-components-and-where-they-live_instructions.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("react/hub/02_dissecting-props_instructions.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("react/hub/04_solution-passing-props_instructions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("react/hub/05_self-review-passing-props_quiz.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("react/hub/07_props-and-children_instructions.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("react/hub/08_styling-jsx-elements_instructions.pdf").load();
        }else if (position == 21) {
            binding.pdfView1.fromAsset("react/hub/10_jsx-syntax-and-the-arrow-function_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("react/hub/12_ternary-operators-and-functions-in-jsx_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("react/hub/13_expressions-as-props_instructions.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("react/hub/15_solution-multiple-components_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("react/hub/16_self-review-multiple-components_quiz.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("react/hub/18_additional-resources_components-and-props.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("react/hub/18_additional-resources_faq-styling.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("react/hub/18_additional-resources_instructions.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("react/hub/18_additional-resources_introducing-jsx.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("react/16_eventful-issues_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("react/17_knowledge-check-events-and-errors_quiz.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("react/18_event-handling-and-embedded-expressions_instructions.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView1.fromAsset("react/19_solution-dynamic-events_instructions.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView1.fromAsset("react/20_self-review-dynamic-events_quiz.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView1.fromAsset("react/21_knowledge-check-dynamic-events-and-how-to-handle-them_quiz.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView1.fromAsset("react/22_additional-resources_events.pdf").load();
        }
        else if (position == 37) {
            binding.pdfView1.fromAsset("react/23_additional-resources_faq-functions.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView1.fromAsset("react/24_additional-resources_handling-events.pdf").load();
        }
        else if (position == 39) {
            binding.pdfView1.fromAsset("react/25_additional-resources_instructions.pdf").load();
        }
        else if (position == 40) {
            binding.pdfView1.fromAsset("react/26_additional-resources_jsx-in-depth.pdf").load();
        }
        else if (position == 41) {
            binding.pdfView1.fromAsset("react/27_data-flow-in-react_instructions.pdf").load();
        }
        else if (position == 42) {
            binding.pdfView1.fromAsset("react/28_knowledge-check-data-flow_quiz.pdf").load();
        }
        else if (position == 43) {
            binding.pdfView1.fromAsset("react/29_using-hooks_instructions.pdf").load();
        }
        else if (position == 44) {
            binding.pdfView1.fromAsset("react/30_knowledge-check-state-the-concept_quiz.pdf").load();
        }
        else if (position == 45) {
            binding.pdfView1.fromAsset("react/31_prop-drilling_instructions.pdf").load();
        }
        else if (position == 46) {
            binding.pdfView1.fromAsset("react/32_knowledge-check-passing-state_quiz.pdf").load();
        }
        else if (position == 47) {
            binding.pdfView1.fromAsset("react/33_additional-resources_faq-state.pdf").load();
        }
        else if (position == 48) {
            binding.pdfView1.fromAsset("react/34_additional-resources_instructions.pdf").load();
        }
        else if (position == 49) {
            binding.pdfView1.fromAsset("react/35_additional-resources_optimizing-performance.pdf").load();
        }
        else if (position == 50) {
            binding.pdfView1.fromAsset("react/36_additional-resources_state-and-lifecycle.pdf").load();
        }
        else if (position == 51) {
            binding.pdfView1.fromAsset("react/37_additional-resources_thinking-in-react.pdf").load();
        }
        else if (position == 52) {
            binding.pdfView1.fromAsset("react/38_additional-resources_update-on-async-rendering.pdf").load();
        }
        else if (position == 53) {
            binding.pdfView1.fromAsset("react/39_navigation_instructions.pdf").load();
        }
        else if (position == 54) {
            binding.pdfView1.fromAsset("react/40_solution-creating-a-route_instructions.pdf").load();
        }
        else if (position == 55) {
            binding.pdfView1.fromAsset("react/41_self-review-creating-a-route_quiz.pdf").load();
        }
        else if (position == 56) {
            binding.pdfView1.fromAsset("react/42_knowledge-check-navigation_quiz.pdf").load();
        }
        else if (position == 57) {
            binding.pdfView1.fromAsset("react/43_applying-conditional-rendering_instructions.pdf").load();
        }
        else if (position == 58) {
            binding.pdfView1.fromAsset("react/44_conditional-components_instructions.pdf").load();
        }
        else if (position == 59) {
            binding.pdfView1.fromAsset("react/45_knowledge-check-conditional-updates_quiz.pdf").load();
        }
        else if (position == 60) {
            binding.pdfView1.fromAsset("react/46_additional-resources_instructions.pdf").load();
        }
        else if (position == 61) {
            binding.pdfView1.fromAsset("react/47_bundling-assets_instructions.pdf").load();
        }
        else if (position == 62) {
            binding.pdfView1.fromAsset("react/48_solution-displaying-images_instructions.pdf").load();
        }
        else if (position == 63) {
            binding.pdfView1.fromAsset("react/49_self-review-displaying-images_quiz.pdf").load();
        }
        else if (position == 64) {
            binding.pdfView1.fromAsset("react/50_media-packages_instructions.pdf").load();
        }
        else if (position == 65) {
            binding.pdfView1.fromAsset("react/51_solution-song-selection_instructions.pdf").load();
        }
        else if (position == 66) {
            binding.pdfView1.fromAsset("react/52_self-review-song-selection_quiz.pdf").load();
        }
        else if (position == 67) {
            binding.pdfView1.fromAsset("react/53_additional-resources_instructions.pdf").load();
        }
        else if (position == 68) {
            binding.pdfView1.fromAsset("react/54__resources.pdf").load();
        }
        else if (position == 69) {
            binding.pdfView1.fromAsset("react/55_about-this-graded-assessment-calculator-app_instructions.pdf").load();
        }
        else if (position == 70) {
            binding.pdfView1.fromAsset("react/56_peer-review-build-a-calculator-app_peer_assignment_instructions.pdf").load();
        }





        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}
