package com.hasibsk.notehasib.python;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.PdfActivity;
import com.hasibsk.notehasib.R;

import java.util.ArrayList;

public class PdfAdapter extends RecyclerView.Adapter<PdfViewHolder> {
    Context context;
    ArrayList<Python> list;

    public PdfAdapter(Context context, ArrayList<Python> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public PdfViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pdf, parent, false);
        return new PdfViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PdfViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Python model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, PdfActivity.class);
                intent.putExtra("title", model.getTitle());
                intent.putExtra("pos", position);
                context.startActivity(intent);
            }
        });

        if (holder.pdfName.getText().toString().length() > 35) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        if (position > 44) {
            // Set the background to green for positions greater than 45
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
            holder.itemView.setAlpha(0f); // Make the view invisible
            holder.itemView.animate().alpha(1f).setDuration(500).start(); // Fade in over 500ms




        } else if (position >= 2 && position <= 4) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        }
        else if (position >= 5 && position <= 6) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);
        }
        else if (position >= 7 && position <= 9) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.box_bf_blue);
        }
        else if (position >= 10 && position <= 12) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradiant_1);
        }
        else if (position >= 13 && position <= 15) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }
        else if (position >= 16 && position <= 18) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_2);
        }
        else if (position >= 19 && position <= 21) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_3);
        }
        else if (position >= 22 && position <= 24) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position >= 25 && position <= 27) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_5);
        }
        else if (position >= 28 && position <= 30) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_6);
        }
        else if (position >= 31 && position <= 33) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }
        else if (position >= 34 && position <= 36) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 37 && position <= 39) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        }
        else if (position >= 40 && position <= 42) {
            // Set the background to orange for positions 1 to 3
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_10);
        }




        else {
            // Reset the background for other positions to avoid reusing the wrong background
            holder.itemView.setBackgroundResource(R.drawable.background_bg); // Replace with your default background
        }




    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
