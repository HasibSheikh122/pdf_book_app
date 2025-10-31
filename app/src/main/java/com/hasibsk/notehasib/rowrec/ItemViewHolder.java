package com.hasibsk.notehasib.rowrec;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

public class ItemViewHolder extends RecyclerView.ViewHolder {
    TextView textItem;
    CardView pic;

    public ItemViewHolder(@NonNull View itemView) {
        super(itemView);
        textItem = itemView.findViewById(R.id.textItem);
        pic = itemView.findViewById(R.id.pic);

    }
}
