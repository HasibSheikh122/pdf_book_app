package com.hasibsk.notehasib.kuet;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

public class KuetViewHolder extends RecyclerView.ViewHolder {
    TextView pdfName;
    ImageView pdfImg;


    public KuetViewHolder(@NonNull View itemView) {
        super(itemView);

        pdfName = itemView.findViewById(R.id.pdfName1);
        pdfImg = itemView.findViewById(R.id.textPdfImg1);
    }
}
