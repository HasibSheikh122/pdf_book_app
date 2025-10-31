package com.hasibsk.notehasib.DRF;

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

public class DrfAdapter extends RecyclerView.Adapter<DrfViewHolder> {
    Context context;
    List<Drf> list;

    public DrfAdapter(Context context, List<Drf> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public DrfViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);

        return new DrfViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DrfViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Drf model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DrfPdfViewActivity.class);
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

        if (position >= 0 && position <= 8){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);
        } else if (position >= 9 && position <= 12) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_marun);
        }
        else if (position >= 13 && position <= 19) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 20 && position <= 23) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_10);
        }
        else if (position >= 24 && position <= 26) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        }
        else if (position >= 27 && position <= 29) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_2);
        }
        else if (position >= 30 && position <= 33) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position >= 34 && position <= 38) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }



    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
