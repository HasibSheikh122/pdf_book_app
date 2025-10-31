package com.hasibsk.notehasib.pandas;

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
import com.hasibsk.notehasib.node.NodeViewHolder;

import java.util.List;

public class PandasAdapter extends RecyclerView.Adapter<PandasViewHolder> {
    Context context;
    List<Pandas> list;

    public PandasAdapter(Context context, List<Pandas> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public PandasViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new PandasViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PandasViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Pandas model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, PandasPDFActivity.class);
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

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
