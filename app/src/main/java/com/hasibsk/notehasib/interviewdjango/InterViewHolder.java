package com.hasibsk.notehasib.interviewdjango;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

public class InterViewHolder extends RecyclerView.ViewHolder {
    TextView pdfName;
    ImageView pdfImg;
    public InterViewHolder(@NonNull View itemView) {
        super(itemView);
        pdfName = itemView.findViewById(R.id.pdfName1);
        pdfImg = itemView.findViewById(R.id.textPdfImg1);
    }
}
