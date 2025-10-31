package com.hasibsk.notehasib.Native;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.databinding.ActivityNativePdfViewBinding;
import com.hasibsk.notehasib.databinding.ActivityNodePdfViewBinding;

public class NativePdfViewActivity extends AppCompatActivity {
    ActivityNativePdfViewBinding binding;
    private String title;
    private int position;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNativePdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);

        if (position == 0){
            binding.pdfView1.fromAsset("native/01_course-syllabus_instructions.pdf").load();
        } else if (position == 1) {
            binding.pdfView1.fromAsset("native/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        else if (position == 2) {
            binding.pdfView1.fromAsset("native/03_additional-resources_getting-started.pdf").load();
        }
        else if (position == 3) {
            binding.pdfView1.fromAsset("native/04_additional-resources_instructions.pdf").load();
        }
        else if (position == 4) {
            binding.pdfView1.fromAsset("native/05_benefits-of-react-native_instructions.pdf").load();
        }
        else if (position == 5) {
            binding.pdfView1.fromAsset("native/06_building-react-native-apps-with-expo_instructions.pdf").load();
        }
        else if (position == 6) {
            binding.pdfView1.fromAsset("native/07_knowledge-check-introduction-to-react-native_quiz.pdf").load();
        }
        else if (position == 7) {
            binding.pdfView1.fromAsset("native/08_additional-resources_instructions.pdf").load();
        }
        else if (position == 8) {
            binding.pdfView1.fromAsset("native/09_exploring-building-a-component_instructions.pdf").load();
        }
        else if (position == 9) {
            binding.pdfView1.fromAsset("native/10_exercise-your-first-react-native-component_instructions.pdf").load();
        }
        else if (position == 10) {
            binding.pdfView1.fromAsset("native/11_self-review-your-first-react-native-component_quiz.pdf").load();
        }
        else if (position == 11) {
            binding.pdfView1.fromAsset("native/12_knowledge-check-react-native-components_quiz.pdf").load();
        }
        else if (position == 12) {
            binding.pdfView1.fromAsset("native/13_additional-resources_instructions.pdf").load();
        }
        else if (position == 13) {
            binding.pdfView1.fromAsset("native/14_explore-the-view-and-text-components_instructions.pdf").load();
        }
        else if (position == 14) {
            binding.pdfView1.fromAsset("native/15_exercise-build-a-react-native-screen_instructions.pdf").load();
        }
        else if (position == 15) {
            binding.pdfView1.fromAsset("native/16_self-review-build-a-react-native-screen_quiz.pdf").load();
        }
        else if (position == 16) {
            binding.pdfView1.fromAsset("native/17_explore-the-scrollview-component_instructions.pdf").load();
        }
        else if (position == 17) {
            binding.pdfView1.fromAsset("native/18_exercise-build-a-scrollable-component_instructions.pdf").load();
        }
        else if (position == 18) {
            binding.pdfView1.fromAsset("native/19_self-review-build-a-scrollable-component_quiz.pdf").load();
        }
        else if (position == 19) {
            binding.pdfView1.fromAsset("native/20_knowledge-check-views-text-and-scrollable-components_quiz.pdf").load();
        }
        else if (position == 20) {
            binding.pdfView1.fromAsset("native/21_additional-resources_instructions.pdf").load();
        }else if (position == 21) {
            binding.pdfView1.fromAsset("native/22_styling-using-stylesheet_instructions.pdf").load();
        }
        else if (position == 22) {
            binding.pdfView1.fromAsset("native/23_exercise-style-a-component_instructions.pdf").load();
        }
        else if (position == 23) {
            binding.pdfView1.fromAsset("native/24_self-review-style-a-component_quiz.pdf").load();
        }
        else if (position == 24) {
            binding.pdfView1.fromAsset("native/25_additional-resources_instructions.pdf").load();
        }
        else if (position == 25) {
            binding.pdfView1.fromAsset("native/26_explore-the-flatlist-component_instructions.pdf").load();
        }
        else if (position == 26) {
            binding.pdfView1.fromAsset("native/27_exercise-render-a-large-list-using-flatlist_instructions.pdf").load();
        }
        else if (position == 27) {
            binding.pdfView1.fromAsset("native/28_self-review-render-a-large-list-using-flatlist_quiz.pdf").load();
        }
        else if (position == 28) {
            binding.pdfView1.fromAsset("native/29_knowledge-check-render-large-lists-with-flatlist_quiz.pdf").load();
        }
        else if (position == 29) {
            binding.pdfView1.fromAsset("native/30_additional-resources_instructions.pdf").load();
        }
        else if (position == 30) {
            binding.pdfView1.fromAsset("native/31_explore-the-sectionlist-component_instructions.pdf").load();
        }
        else if (position == 31) {
            binding.pdfView1.fromAsset("native/32_exercise-render-a-large-list-using-sectionlist_instructions.pdf").load();
        }
        else if (position == 32) {
            binding.pdfView1.fromAsset("native/33_self-review-render-a-large-list-using-sectionlist_quiz.pdf").load();
        }
        else if (position == 33) {
            binding.pdfView1.fromAsset("native/34_knowledge-check-render-large-lists-with-sectionlist_quiz.pdf").load();
        }
        else if (position == 34) {
            binding.pdfView1.fromAsset("native/35_additional-resources_instructions.pdf").load();
        }
        else if (position == 35) {
            binding.pdfView1.fromAsset("native/36_textinput-component-and-its-features_instructions.pdf").load();
        }
        else if (position == 36) {
            binding.pdfView1.fromAsset("native/37_exercise-create-a-textinput-component_instructions.pdf").load();
        }
        else if (position == 37) {
            binding.pdfView1.fromAsset("native/38_self-review-create-a-textinput-component_quiz.pdf").load();
        }
        else if (position == 38) {
            binding.pdfView1.fromAsset("native/39_tips-and-tricks-to-handle-the-virtual-keyboard_instructions.pdf").load();
        }
        else if (position == 39) {
            binding.pdfView1.fromAsset("native/40_knowledge-check-accept-user-input_quiz.pdf").load();
        }
        else if (position == 40) {
            binding.pdfView1.fromAsset("native/41_additional-resources_instructions.pdf").load();
        }
        else if (position == 41) {
            binding.pdfView1.fromAsset("native/42_common-props-of-textinput-component_instructions.pdf").load();
        }
        else if (position == 42) {
            binding.pdfView1.fromAsset("native/43_exercise-create-a-login-page_instructions.pdf").load();
        }
        else if (position == 43) {
            binding.pdfView1.fromAsset("native/44_self-review-create-a-login-page_quiz.pdf").load();
        }
        else if (position == 44) {
            binding.pdfView1.fromAsset("native/45_textinput-methods_instructions.pdf").load();
        }
        else if (position == 45) {
            binding.pdfView1.fromAsset("native/46_knowledge-check-props-and-methods-in-textinput_quiz.pdf").load();
        }
        else if (position == 46) {
            binding.pdfView1.fromAsset("native/47_additional-resources_instructions.pdf").load();
        }
        else if (position == 47) {
            binding.pdfView1.fromAsset("native/48_exploring-pressable_instructions.pdf").load();
        }
        else if (position == 48) {
            binding.pdfView1.fromAsset("native/49_exercise-create-a-clickable-text-area-with-pressable_instructions.pdf").load();
        }
        else if (position == 49) {
            binding.pdfView1.fromAsset("native/50_self-review-create-a-clickable-text-area-with-pressable_quiz.pdf").load();
        }
        else if (position == 50) {
            binding.pdfView1.fromAsset("native/51_knowledge-check-pressable-component_quiz.pdf").load();
        }
        else if (position == 51) {
            binding.pdfView1.fromAsset("native/52_additional-resources_instructions.pdf").load();
        }
        else if (position == 52) {
            binding.pdfView1.fromAsset("native/53_exploring-the-image-component_instructions.pdf").load();
        }
        else if (position == 53) {
            binding.pdfView1.fromAsset("native/54_exploring-props-to-the-image-component_instructions.pdf").load();
        }
        else if (position == 54) {
            binding.pdfView1.fromAsset("native/55_exercise-displaying-images-in-your-app_instructions.pdf").load();
        }
        else if (position == 55) {
            binding.pdfView1.fromAsset("native/56_self-review-displaying-images-in-your-app_quiz.pdf").load();
        }
        else if (position == 56) {
            binding.pdfView1.fromAsset("native/57_knowledge-check-images-in-react-native_quiz.pdf").load();
        }
        else if (position == 57) {
            binding.pdfView1.fromAsset("native/58_additional-resources_instructions.pdf").load();
        }
        else if (position == 58) {
            binding.pdfView1.fromAsset("native/59_exploring-the-usecolorscheme-hook_instructions.pdf").load();
        }
        else if (position == 59) {
            binding.pdfView1.fromAsset("native/60_explore-the-usewindowdimensions-hook_instructions.pdf").load();
        }
        else if (position == 60) {
            binding.pdfView1.fromAsset("native/61_exploring-other-community-hooks_instructions.pdf").load();
        }
        else if (position == 61) {
            binding.pdfView1.fromAsset("native/62_exercise-hooks-in-react-native_instructions.pdf").load();
        }
        else if (position == 62) {
            binding.pdfView1.fromAsset("native/63_knowledge-check-hooks-in-react-native_quiz.pdf").load();
        }
        else if (position == 63) {
            binding.pdfView1.fromAsset("native/64_self-review-hooks-in-react-native_quiz.pdf").load();
        }
        else if (position == 64) {
            binding.pdfView1.fromAsset("native/65_additional-resources_hooks-intro.pdf").load();
        }
        else if (position == 65) {
            binding.pdfView1.fromAsset("native/66_additional-resources_instructions.pdf").load();
        }
        else if (position == 66) {
            binding.pdfView1.fromAsset("native/67_installation-and-setup-of-react-navigation_instructions.pdf").load();
        }
        else if (position == 67) {
            binding.pdfView1.fromAsset("native/68_creating-and-configuring-native-stack-navigator_instructions.pdf").load();
        }
        else if (position == 68) {
            binding.pdfView1.fromAsset("native/69_exercise-set-up-routes_instructions.pdf").load();
        }
        else if (position == 69) {
            binding.pdfView1.fromAsset("native/70_passing-props-to-screen_instructions.pdf").load();
        }
        else if (position == 70) {
            binding.pdfView1.fromAsset("native/71_self-review-set-up-routes_quiz.pdf").load();
        }
        else if (position == 71) {
            binding.pdfView1.fromAsset("native/72_knowledge-check-introduction-to-react-navigation_quiz.pdf").load();
        }

        else if (position == 72) {
            binding.pdfView1.fromAsset("native/73_additional-resources_instructions.pdf").load();
        }
        else if (position == 73) {
            binding.pdfView1.fromAsset("native/74_navigating-to-a-screen_instructions.pdf").load();
        }
        else if (position == 74) {
            binding.pdfView1.fromAsset("native/75_exercise-moving-between-screens_instructions.pdf").load();
        }
        else if (position == 75) {
            binding.pdfView1.fromAsset("native/76_self-review-moving-between-screens_quiz.pdf").load();
        }
        else if (position == 76) {
            binding.pdfView1.fromAsset("native/77_knowledge-check-moving-between-screens_quiz.pdf").load();
        }
        else if (position == 77) {
            binding.pdfView1.fromAsset("native/78_additional-resources_instructions.pdf").load();
        }
        else if (position == 78) {
            binding.pdfView1.fromAsset("native/79_exploring-tab-navigation_instructions.pdf").load();
        }
        else if (position == 79) {
            binding.pdfView1.fromAsset("native/80_exercise-configure-tab-navigation_instructions.pdf").load();
        }
        else if (position == 80) {
            binding.pdfView1.fromAsset("native/81_self-review-configure-tab-navigation_quiz.pdf").load();
        }
        else if (position == 81) {
            binding.pdfView1.fromAsset("native/82_knowledge-check-tab-navigation_quiz.pdf").load();
        }
        else if (position == 82) {
            binding.pdfView1.fromAsset("native/83_additional-resources_instructions.pdf").load();
        }
        else if (position == 83) {
            binding.pdfView1.fromAsset("native/84_exploring-drawer-navigation_instructions.pdf").load();
        }
        else if (position == 84) {
            binding.pdfView1.fromAsset("native/85_exercise-configure-drawer-navigation_instructions.pdf").load();
        }
        else if (position == 85) {
            binding.pdfView1.fromAsset("native/86_self-review-configure-drawer-navigation_quiz.pdf").load();
        }
        else if (position == 86) {
            binding.pdfView1.fromAsset("native/87_knowledge-check-drawer-navigation_quiz.pdf").load();
        }
        else if (position == 87) {
            binding.pdfView1.fromAsset("native/88_additional-resources_instructions.pdf").load();
        }







        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });



    }
}
