package com.hasibsk.notehasib.djangobackend;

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
import com.hasibsk.notehasib.django.DjangoPdfViewActivity;

import java.util.List;

public class BackAdapter extends RecyclerView.Adapter<BackViewHolder> {
    Context context;
    List<Back> list;

    public BackAdapter(Context context, List<Back> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public BackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new BackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BackViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Back model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, BackPdfViewActivity.class);
                intent.putExtra("name",model.getTitle());
                intent.putExtra("post", position);
                context.startActivity(intent);
            }
        });

        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        if (position >= 0 && position <= 2){
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradiant_1);
        } else if (position >= 3 && position <= 9) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }
        else if (position >= 10 && position <= 18) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_3);
        }
        else if (position >= 19 && position <= 24) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 25 && position <= 31) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_14);
        }




    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
