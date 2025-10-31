package com.hasibsk.notehasib.pandas;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

public class PandasViewHolder extends RecyclerView.ViewHolder {
    TextView pdfName;
    ImageView pdfImg;
    public PandasViewHolder(@NonNull View itemView) {
        super(itemView);
        pdfName = itemView.findViewById(R.id.pdfName1);
        pdfImg = itemView.findViewById(R.id.textPdfImg1);
    }
}
