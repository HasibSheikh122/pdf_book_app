package com.hasibsk.notehasib.React;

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
import com.hasibsk.notehasib.pandas.PandasPDFActivity;

import java.util.List;

public class ReactAdapter extends RecyclerView.Adapter<ReactViewHolder> {
    Context context;
    List<React> list;

    public ReactAdapter(Context context, List<React> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ReactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new ReactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReactViewHolder holder, @SuppressLint("RecyclerView") int position) {
        React model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ReactPdfViewActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post", position);
                Log.d("NodeAdapter", "Title: " + model.getTitle() + ", Position: " + position);
                Toast.makeText(context, "Pdf Open Successfully", Toast.LENGTH_SHORT).show();
                context.startActivity(intent);
            }
        });
        if (holder.pdfName.getText().toString().length() > 35) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }
        if (position >= 0 && position <= 6){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_marun);
        } else if (position >= 7 && position <= 14) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position >= 15 && position <= 29) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 30 && position <= 40) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }
        else if (position >= 41 && position <= 52) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_10);
        }
        else if (position >= 53 && position <= 60) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);
        }
        else if (position >= 61 && position <= 67) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_2);
        }
        else if (position >= 68 && position <= 70) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
