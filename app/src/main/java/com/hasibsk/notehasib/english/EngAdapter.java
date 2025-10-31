package com.hasibsk.notehasib.english;

import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;

import java.util.List;

public class EngAdapter extends RecyclerView.Adapter<EngViewHolder> {
    Context context;
    List<Eng> list;

    public EngAdapter(Context context, List<Eng> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public EngViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new EngViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EngViewHolder holder, int position) {
        Eng model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, EngPDFActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post",position);
                context.startActivity(intent);
            }
        });

        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        if (position == 0){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        } else if (position == 1) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradiant_1);
        } else if (position >= 2 && position <= 4) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }

        else if (position >= 7 && position <= 10) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
