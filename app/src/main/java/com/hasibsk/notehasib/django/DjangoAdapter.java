package com.hasibsk.notehasib.django;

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
import com.hasibsk.notehasib.node.Node;
import com.hasibsk.notehasib.node.NodeViewHolder;

import java.util.List;

public class DjangoAdapter extends RecyclerView.Adapter<DjangoViewHolder> {
    Context context;
    List<Django> list;

    public DjangoAdapter(Context context, List<Django> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public DjangoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new DjangoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DjangoViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Django model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DjangoPdfViewActivity.class);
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
        if (position == 0){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        }
        else if (position >= 1 && position <= 3) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);
        }
        else if (position >= 4 && position <= 10) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }
        else if (position == 11) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        } else if (position >= 12 && position <= 14) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_3);
        }
        else if (position >= 15 && position <= 17) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_5);
        }
        else if (position >= 18 && position <= 20) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_6);
        }
        else if (position >= 21 && position <= 24) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }
        else if (position >= 25 && position <= 27) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 28 && position <= 30) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
