package com.hasibsk.notehasib.Native;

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
import com.hasibsk.notehasib.kuet.KuetPDFActivity;

import java.util.List;

public class NativeAdapter extends RecyclerView.Adapter<NativeViewHolder> {
    Context context;
    List<Native> list;

    public NativeAdapter(Context context, List<Native> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public NativeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.node_item, parent, false);
        return new NativeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NativeViewHolder holder, @SuppressLint("RecyclerView") int position) {
        Native model = list.get(position);
        holder.pdfName.setText(model.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, NativePdfViewActivity.class);
                intent.putExtra("name", model.getTitle());
                intent.putExtra("post", position);
                context.startActivity(intent);
            }
        });

        if (holder.pdfName.getText().toString().length() > 30) {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16); // Decrease the font size
        } else {
            holder.pdfName.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Default font size
        }


        if (position >= 0 && position <= 3){
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_3);
        } else if (position >= 4 && position <= 7) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_2);
        }
        else if (position >= 8 && position <= 12) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradiant_1);
        }
        else if (position >= 13 && position <= 20) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }
        else if (position >= 21 && position <= 24) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_4);
        }
        else if (position >= 25 && position <= 29) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_5);
        }
        else if (position >= 30 && position <= 34) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_6);
        }
        else if (position >= 35 && position <= 40) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_9);

        }
        else if (position >= 41 && position <= 46) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_7);
        }
        else if (position >= 47 && position <= 51) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_10);
        }
        else if (position >= 52 && position <= 57) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_11);
        }
        else if (position >= 58 && position <= 65) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_12);
        }
        else if (position >= 66 && position <= 72) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_13);
        }
        else if (position >= 73 && position <= 77) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_14);
        }
        else if (position >= 78 && position <= 82) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient2);
        }
        else if (position >= 83 && position <= 87) {
            holder.itemView.setBackgroundResource(R.drawable.hasib_gradient_8);
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
