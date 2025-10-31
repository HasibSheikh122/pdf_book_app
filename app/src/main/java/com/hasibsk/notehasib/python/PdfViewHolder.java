package com.hasibsk.notehasib.python;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

public class PdfViewHolder extends RecyclerView.ViewHolder {
    TextView pdfName;
    ImageView pdfImg;
    @SuppressLint("WrongViewCast")
    public PdfViewHolder(@NonNull View itemView) {
        super(itemView);
        pdfName = itemView.findViewById(R.id.pdfName);
        pdfImg = itemView.findViewById(R.id.textPdfImg);

    }
}
