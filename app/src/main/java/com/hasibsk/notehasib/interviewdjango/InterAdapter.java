package com.hasibsk.notehasib.interviewdjango;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.numpy.NumpyPdfViewActivity;

import java.util.List;

public class InterAdapter extends RecyclerView.Adapter<InterViewHolder> {
    Context context;
    List<Inter> list;

    public InterAdapter(Context context, List<Inter> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public InterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);

        return new InterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InterViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Inter model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, InterPdfViewActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post", position);
                Toast.makeText(context, "Pdf Open Successfully", Toast.LENGTH_SHORT).show();
                context.startActivity(intent);

            }
        });
        holder.itemView.setAlpha(0f);
        holder.itemView.animate().alpha(1f).setDuration(500).start();
        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }

        if (position >= 0 && position <= 2){
            holder.itemView.setBackgroundResource(R.drawable.bg_box_orange);
        } else if (position >= 3 && position <= 8) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_lightgreen);

        }
        else if (position >= 9 && position <= 15) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_marun);

        }
        else if (position >= 16 && position <= 23) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_pink);

        }
        else if (position >= 24 && position <= 30) {
            holder.itemView.setBackgroundResource(R.drawable.bg_box_aqua);

        }
        else if (position >= 31 && position <= 35) {
            holder.itemView.setBackgroundResource(R.drawable.box_bf_blue);

        }
        else if (position >= 36 && position <= 39) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);

        }



    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
