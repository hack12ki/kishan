package com.example.money_manager.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.money_manager.Database.entity.Transaction;
import com.example.money_manager.Models.TransDailyRVList;
import com.example.money_manager.R;

import java.lang.reflect.Array;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransDailyRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    final Context context;
    List<TransDailyRVList> list;
    private final int TYPE_HEADER = 0;
    private final int TYPE_DATA = 1;
    final static int TRANS_TYPE_REPEAT = 0;
    final static int TRANS_TYPE_INSTALLMENT = 1;
    final static int TRANS_TYPE_NONE = 2;
    final static int TRANS_TYPE_INCOME = 0;
    final static int TRANS_TYPE_EXPENSE = 1;
    final static int TRANS_TYPE_TRANSFER = 2;

    public TransDailyRVAdapter(Context context, List<TransDailyRVList> list){
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if(viewType == TYPE_HEADER){
            View view = LayoutInflater.from(context).inflate(R.layout.layout_recyclerview_trans_daily_header,parent,false);
            return new HeaderViewHolder(view);
        }
        else if(viewType == TYPE_DATA){
            View view = LayoutInflater.from(context).inflate(R.layout.layout_recyclerview_trans_daily_item,parent,false);
            return new DataViewHolder(view);
        }
        return null;
    }



    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if(holder instanceof HeaderViewHolder){
            long timestamp = list.get(position).getTimeStamp();
            double income = list.get(position).getIncome();
            double expense = list.get(position).getExpense();

            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(timestamp);

            ((HeaderViewHolder) holder).txtDate.setText(String.valueOf(calendar.get(Calendar.DATE)));
            SimpleDateFormat sdf = new SimpleDateFormat("EEE", Locale.getDefault());
            String weekDay = sdf.format(calendar.getTime());
            ((HeaderViewHolder) holder).txtDayOfWeek.setText(weekDay);
            String month = String.format("%02d.%04d",calendar.get(Calendar.MONTH)+1,calendar.get(Calendar.YEAR));
            ((HeaderViewHolder) holder).txtMonth.setText(month);
            ((HeaderViewHolder) holder).txtIncome.setText("$ "+ String.format("%.2f",income));
            ((HeaderViewHolder) holder).txtExpense.setText("$ "+ String.format("%.2f",expense));

        }
        else if(holder instanceof DataViewHolder){
            Transaction transaction = list.get(position).getTransaction();

            String installment = transaction.getNote();

            if(transaction.getSubCategory().isEmpty())
                ((DataViewHolder) holder).txtSubCategory.setVisibility(View.GONE);
            else
                ((DataViewHolder) holder).txtSubCategory.setVisibility(View.VISIBLE);

            if(transaction.getTypeReptInst() == TRANS_TYPE_REPEAT){
                ArrayList<String> temp = new ArrayList<>(Arrays.asList(context.getResources().getStringArray(R.array.repeatItems)));
                installment += (" ("+(temp.get(transaction.getRepeatInstallment()))+")");
            }
            else if(transaction.getTypeReptInst() == TRANS_TYPE_INSTALLMENT) {
                installment += (" (?"+(transaction.getRepeatInstallment())+")");
            }

            if(installment.isEmpty())
                ((DataViewHolder) holder).txtInstallment.setVisibility(View.GONE);
            else
                ((DataViewHolder) holder).txtInstallment.setVisibility(View.VISIBLE);

            ((DataViewHolder) holder).txtCategory.setText(transaction.getCategory());
            ((DataViewHolder) holder).txtSubCategory.setText(transaction.getSubCategory());
            ((DataViewHolder) holder).txtInstallment.setText(installment);
            ((DataViewHolder) holder).txtAccount.setText(transaction.getAccount());
            ((DataViewHolder) holder).txtAmount.setText("$ " + String.format("%.2f",transaction.getAmount()));

            switch (transaction.getType()){
                case TRANS_TYPE_INCOME:
                    ((DataViewHolder) holder).txtAmount.setTextColor(context.getResources().getColor(R.color.blue));
                    break;
                case TRANS_TYPE_EXPENSE:
                    ((DataViewHolder) holder).txtAmount.setTextColor(context.getResources().getColor(R.color.orange));
                    break;
                case TRANS_TYPE_TRANSFER:
                    ((DataViewHolder) holder).txtCategory.setText("Transfer");
                    ((DataViewHolder) holder).txtAccount.setText(transaction.getFrom()+" → "+transaction.getTo());
                    ((DataViewHolder) holder).txtAmount.setTextColor(context.getResources().getColor(R.color.offBlack));
            }
        }
    }



    @Override
    public int getItemViewType(int position) {

        if(list.get(position).getType() == TYPE_HEADER){
            return TYPE_HEADER;
        }
        else{
            return TYPE_DATA;
        }
    }
    @Override
    public int getItemCount() {
        return list.size();
    }


    public class HeaderViewHolder extends RecyclerView.ViewHolder{

        TextView txtDate,txtDayOfWeek,txtMonth,txtIncome,txtExpense;
        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtDayOfWeek = itemView.findViewById(R.id.txtDayOfWeek);
            txtMonth = itemView.findViewById(R.id.txtMonth);
            txtIncome = itemView.findViewById(R.id.txtIncome);
            txtExpense = itemView.findViewById(R.id.txtExpense);
        }
    }
    public class DataViewHolder extends RecyclerView.ViewHolder{

        TextView txtCategory,txtSubCategory,txtInstallment,txtAccount,txtAmount;
        public DataViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCategory = itemView.findViewById(R.id.txtCategory);
            txtSubCategory = itemView.findViewById(R.id.txtSubCategory);
            txtInstallment = itemView.findViewById(R.id.txtInstallment);
            txtAccount = itemView.findViewById(R.id.txtAccount);
            txtAmount = itemView.findViewById(R.id.txtAmount);

        }
    }


}
