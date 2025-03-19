package com.example.money_manager.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.money_manager.Models.RecyclerViewNormal;
import com.example.money_manager.R;

import java.util.ArrayList;

public class NormalRVAdapter extends RecyclerView.Adapter<NormalRVAdapter.ViewHolder> {

    Context context;
    ArrayList<RecyclerViewNormal> arrayList;
    String type;
    SelectedDataListener listener;

    public interface SelectedDataListener {
       void onItemSelected(int data);
    }

    public NormalRVAdapter(Context context, ArrayList<RecyclerViewNormal> arrayList, SelectedDataListener listener, String type){
        this.context = context;
        this.arrayList = arrayList;
        this.type = type;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_recyclerview_text2,parent,false);
        ViewHolder viewHolder =new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        String category = arrayList.get(position).getCategory();
        String txt1 = arrayList.get(position).getTxt1();
        String txt2 = arrayList.get(position).getTxt2();

        holder.txtCategory.setText(category);
        holder.txt1.setText(txt1);
        holder.txt2.setText(txt2);

        if(category.isEmpty()){
            holder.rlCategory.setVisibility(View.GONE);
        }
        else{
            holder.rlItem.setVisibility(View.GONE);
        }

        holder.rlItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(type.equals("Repeat"))
                    RepeatOnClickListener(holder,position,view);

            }
        });

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView txt1,txt2,txtCategory;
        RelativeLayout rlCategory,rlItem;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txt1 = itemView.findViewById(R.id.txt1);
            txt2 = itemView.findViewById(R.id.txt2);
            txtCategory = itemView.findViewById(R.id.txtCategory);
            rlCategory = itemView.findViewById(R.id.rlCategory);
            rlItem = itemView.findViewById(R.id.rlItem);

        }
    }

    private void RepeatOnClickListener(ViewHolder holder, int position, View view) {
        listener.onItemSelected(position);
    }

}
