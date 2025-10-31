package com.hasibsk.notehasib.node;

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

import com.hasibsk.notehasib.PdfActivity;
import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.python.PdfViewHolder;
import com.hasibsk.notehasib.python.Python;

import java.util.ArrayList;
import java.util.List;

public class NodeAdapter extends RecyclerView.Adapter<NodeViewHolder> {
    Context context;
    List<Node> list;

    public NodeAdapter(Context context, ArrayList<Node> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public NodeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new NodeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NodeViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Node model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, NodePdfViewActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post", position);
                Log.d("NodeAdapter", "Title: " + model.getTitle() + ", Position: " + position);
                Toast.makeText(context, "Hasib sk", Toast.LENGTH_SHORT).show();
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
