package com.hasibsk.notehasib.backend;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.android.AndroidPdfViewActivity;

import java.util.List;

public class BackendAdapter extends RecyclerView.Adapter<BackendViewHolder> {
    Context context;
    List<Backend> list;

    public BackendAdapter(Context context, List<Backend> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public BackendViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new BackendViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BackendViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Backend model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, BackendPdfViewActivity.class);
                intent.putExtra("name",model.getTitle());
                intent.putExtra("post", position);
                context.startActivity(intent);
            }
        });
        holder.itemView.setAlpha(0f); // Make the view invisible
        holder.itemView.animate().alpha(1f).setDuration(500).start();

        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        if(position >= 0 && position <= 3){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        } else if (position >= 4 && position <= 13) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);
        }
        else if (position >= 14 && position <= 19) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position >= 20 && position <= 27) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        }
        else if (position >= 28 && position <= 35) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 36 && position <= 43) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_2);
        }
        else if (position >= 44 && position <= 52) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_6);
        }
        else if (position >= 53 && position <= 55) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
