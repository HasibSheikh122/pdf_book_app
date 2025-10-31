package com.hasibsk.notehasib.Database;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.backend.BackendPdfViewActivity;

import java.util.List;

public class DataAdapter extends RecyclerView.Adapter<DataViewHolder> {
    Context context;
    List<Data> list;

    public DataAdapter(Context context, List<Data> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public DataViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new DataViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DataViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Data model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DataPdfViewActivity.class);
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

        if (position >= 0 && position <= 10){
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        } else if (position >= 11 && position <= 19) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
