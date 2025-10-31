package com.hasibsk.notehasib.numpy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.node.NodePdfViewActivity;

import java.util.List;

public class NumpyAdapter extends RecyclerView.Adapter<NumpyViewHolder> {
    Context context;
    List<Numpy> list;

    public NumpyAdapter(Context context, List<Numpy> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public NumpyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new NumpyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NumpyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Numpy model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, NumpyPdfViewActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post", position);
                Toast.makeText(context, "Pdf Open Successfully", Toast.LENGTH_SHORT).show();
                context.startActivity(intent);

            }
        });

        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        holder.itemView.setAlpha(0f);
        holder.itemView.animate().alpha(1f).setDuration(500).start();

        if (position == 0){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        } else if (position == 1) {
            holder.itemView.setBackgroundResource(R.drawable.box_bf_blue);
        }
        else if (position == 2) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);
        }
        else if (position == 3) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_gold);
        }
        else if (position == 4) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_lightgreen);
        }
        else if (position == 5) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_marun);
        }
        else if (position == 6) {
            holder.itemView.setBackgroundResource(R.drawable.bg_yellow_box);
        }
        else if (position == 7) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradiant_1);
        }
        else if (position == 8) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }
        else if (position == 9) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_3);
        }
        else if (position == 10) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position == 11) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_5);
        }
        else if (position == 12) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_6);
        }
        else if (position == 13) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }
        else if (position == 14) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
