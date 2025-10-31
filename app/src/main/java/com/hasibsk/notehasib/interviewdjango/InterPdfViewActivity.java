package com.hasibsk.notehasib.interviewdjango;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.hasibsk.notehasib.databinding.ActivityInterPdfViewBinding;

public class InterPdfViewActivity extends AppCompatActivity {
    ActivityInterPdfViewBinding binding;
    private String title;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInterPdfViewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra("name");
        position = getIntent().getIntExtra("post", 0);
        binding.title.setText(title);


        if (position == 0){
            binding.pdfView1.fromAsset("django_interview/01_course-syllabus_instructions.pdf").load();
        }
        if (position == 1){
            binding.pdfView1.fromAsset("django_interview/02_how-to-be-successful-in-this-course_instructions.pdf").load();
        }
        if (position == 2){
            binding.pdfView1.fromAsset("django_interview/03_additional-resources_instructions.pdf").load();
        }
        if (position == 3){
            binding.pdfView1.fromAsset("django_interview/04_what-type-of-interviews-might-you-expect_instructions.pdf").load();
        }
        if (position == 4){
            binding.pdfView1.fromAsset("django_interview/05_pseudocode-step-by-step_instructions.pdf").load();
        }
        if (position == 5){
            binding.pdfView1.fromAsset("django_interview/06_interview-tips_instructions.pdf").load();
        }
        if (position == 6){
            binding.pdfView1.fromAsset("django_interview/07_testing-your-solution_instructions.pdf").load();
        }
        if (position == 7){
            binding.pdfView1.fromAsset("django_interview/08_knowledge-check-the-coding-interview_quiz.pdf").load();
        }
        if (position == 8){
            binding.pdfView1.fromAsset("django_interview/09_additional-resources_instructions.pdf").load();
        }
        if (position == 9){
            binding.pdfView1.fromAsset("django_interview/10_working-in-binary_instructions.pdf").load();
        }
        if (position == 10){
            binding.pdfView1.fromAsset("django_interview/11_defining-solutions_instructions.pdf").load();
        }
        if (position == 11){
            binding.pdfView1.fromAsset("django_interview/12_working-with-time-complexity_instructions.pdf").load();
        }
        if (position == 12){
            binding.pdfView1.fromAsset("django_interview/13_knowledge-check-time-complexity_quiz.pdf").load();
        }if (position == 13){
            binding.pdfView1.fromAsset("django_interview/14_knowledge-check-space-complexity_quiz.pdf").load();
        }
        if (position == 14){
            binding.pdfView1.fromAsset("django_interview/15_additional-resources_instructions.pdf").load();
        }
        if (position == 15){
            binding.pdfView1.fromAsset("django_interview/16_additional-resources_lecture2.pdf").load();
        }
        if (position == 16){
            binding.pdfView1.fromAsset("django_interview/17_strings_instructions.pdf").load();
        }
        if (position == 17){
            binding.pdfView1.fromAsset("django_interview/18_integers_instructions.pdf").load();
        }
        if (position == 18){
            binding.pdfView1.fromAsset("django_interview/19_booleans_instructions.pdf").load();
        }
        if (position == 19){
            binding.pdfView1.fromAsset("django_interview/20_arrays_instructions.pdf").load();
        }
        if (position == 20){
            binding.pdfView1.fromAsset("django_interview/21_objects_instructions.pdf").load();
        }
        if (position == 21){
            binding.pdfView1.fromAsset("django_interview/22_knowledge-check-basic-data-structures_quiz.pdf").load();
        }
        if (position == 22){
            binding.pdfView1.fromAsset("django_interview/23_additional-resources_arrays.pdf").load();
        }
        if (position == 23){
            binding.pdfView1.fromAsset("django_interview/24_additional-resources_instructions.pdf").load();
        }
        if (position == 24){
            binding.pdfView1.fromAsset("django_interview/25_stacks-and-queues-in-different-programming-languages_instructions.pdf").load();
        }
        if (position == 25){
            binding.pdfView1.fromAsset("django_interview/26_trees-in-different-programming-languages_instructions.pdf").load();
        }
        if (position == 26){
            binding.pdfView1.fromAsset("django_interview/27_lists-and-sets-in-different-programming-languages_instructions.pdf").load();
        }
        if (position == 27){
            binding.pdfView1.fromAsset("django_interview/28_knowledge-check-collection-data-structures_quiz.pdf").load();
        }
        if (position == 28){
            binding.pdfView1.fromAsset("django_interview/29_additional-resources_2_Array_Based_Lists.pdf").load();
        }
        if (position == 29){
            binding.pdfView1.fromAsset("django_interview/30_additional-resources_csharp_collections.pdf").load();
        }
        if (position == 30){
            binding.pdfView1.fromAsset("django_interview/31_additional-resources_instructions.pdf").load();
        }
        if (position == 31){
            binding.pdfView1.fromAsset("django_interview/32_hash-tables-in-different-programming-languages_instructions.pdf").load();
        }
        if (position == 32){
            binding.pdfView1.fromAsset("django_interview/33_heaps-and-graphs-in-different-programming-languages_instructions.pdf").load();
        }
        if (position == 33){
            binding.pdfView1.fromAsset("django_interview/34_knowledge-check-advanced-data-structures_quiz.pdf").load();
        }
        if (position == 34){
            binding.pdfView1.fromAsset("django_interview/35_additional-resources_heaps.pdf").load();
        }
        if (position == 35){
            binding.pdfView1.fromAsset("django_interview/36_additional-resources_instructions.pdf").load();
        }
        if (position == 36){
            binding.pdfView1.fromAsset("django_interview/37_time-and-space-complexity-in-sorting-algorithms_instructions.pdf").load();
        }
        if (position == 37){
            binding.pdfView1.fromAsset("django_interview/38_time-and-space-complexity-in-search-algorithms_instructions.pdf").load();
        }
        if (position == 38){
            binding.pdfView1.fromAsset("django_interview/39_knowledge-check-sorting-and-searching_quiz.pdf").load();
        }
        if (position == 39){
            binding.pdfView1.fromAsset("django_interview/40_additional-resources_instructions.pdf").load();
        }



        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });




    }
}
