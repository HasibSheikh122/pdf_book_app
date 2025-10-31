package com.hasibsk.notehasib.rowrec;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hasibsk.notehasib.DRF.DrfActivity;
import com.hasibsk.notehasib.Native.NativeActivity;
import com.hasibsk.notehasib.R;
import com.hasibsk.notehasib.React.ReactActivity;
import com.hasibsk.notehasib.android.AndroidActivity;
import com.hasibsk.notehasib.backend.BackendActivity;
import com.hasibsk.notehasib.django.DjangoActivity;
import com.hasibsk.notehasib.english.EngActivity;
import com.hasibsk.notehasib.interviewdjango.InterActivity;
import com.hasibsk.notehasib.javascript.JavaScriptActivity;
import com.hasibsk.notehasib.kuet.KuetActivity;
import com.hasibsk.notehasib.node.NodeActivity;
import com.hasibsk.notehasib.numpy.NumpyActivity;
import com.hasibsk.notehasib.python.PythonActivity;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemViewHolder> {
    Context context;
    List<Item> itemList;

    public ItemAdapter(Context context, List<Item> itemList) {
        this.context = context;
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.itemview_layout, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = itemList.get(position);
        holder.textItem.setText(item.getName());

        switch (position){
            case  0:{
                holder.pic.setBackgroundResource(R.drawable.bg_box_green);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, PythonActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  1:{
                holder.pic.setBackgroundResource(R.drawable.background_bg);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, NodeActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  2:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradiant_1);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, JavaScriptActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  3:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient2);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, NumpyActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  4:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_2);
                break;
            }
            case  5:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_3);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, DjangoActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  6:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_4);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, InterActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  7:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_5);
                break;
            }
            case  8:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_6);
                break;
            }
            case 9:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_10);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, AndroidActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  10:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_7);

                break;
            }
            case  11:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_8);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, KuetActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  12:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_10);
                break;
            }
            case  13:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_9);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, BackendActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  14:{
                holder.pic.setBackgroundResource(R.drawable.bg_box_orange);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, ReactActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  15:{
                holder.pic.setBackgroundResource(R.drawable.bg_box_green);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, NativeActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  16:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_8);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, DrfActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  17:{
                holder.pic.setBackgroundResource(R.drawable.bg_box_marun);
                holder.pic.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(context, EngActivity.class);
                        context.startActivity(intent);
                    }
                });
                break;
            }
            case  18:{
                holder.pic.setBackgroundResource(R.drawable.hasib_gradient_9);
                break;
            }




        }


    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
}
