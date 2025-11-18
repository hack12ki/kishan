package com.example.MoneyManager.Adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.MoneyManager.Database.POJO.AccountWithGroup;
import com.example.MoneyManager.R;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AccountsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_NORMAL = 1;
    private static final int TYPE_CARD = 2;

    private final List<Object> items = new ArrayList<>();

    private final List<AccountWithGroup> allAccounts = new ArrayList<>();

    private final Map<String, Boolean> expandedGroups = new LinkedHashMap<>();

    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

    private OnAccountClickListener listener;

    public void updateBalances(Map<Integer, Double> balanceMap) {
        for (Object item : items) {
            if (item instanceof AccountWithGroup) {
                AccountWithGroup acc = (AccountWithGroup) item;
                if (balanceMap.containsKey(acc.accountId)) {
                    acc.amount = balanceMap.get(acc.accountId);
                }
            }
        }
        notifyDataSetChanged();
    }

    public interface OnAccountClickListener {
        void onAccountClick(AccountWithGroup account);
    }
    public void setOnAccountClickListener(OnAccountClickListener listener) {
        this.listener = listener;
    }

    // -------------------- Data Binding --------------------
    public void setData(Map<String, List<AccountWithGroup>> grouped) {
        items.clear();
        allAccounts.clear();
        expandedGroups.clear();

        for (Map.Entry<String, List<AccountWithGroup>> entry : grouped.entrySet()) {
            String group = entry.getKey();
            List<AccountWithGroup> accounts = entry.getValue();

            expandedGroups.put(group, true); // default expanded
            items.add(group);
            items.addAll(accounts);
            allAccounts.addAll(accounts);
        }
        notifyDataSetChanged();
    }
    // -------------------- Expand / Collapse Logic --------------------
    private void toggleGroup(String groupName) {
        boolean isExpanded = expandedGroups.get(groupName);
        expandedGroups.put(groupName, !isExpanded);

        List<Object> newList = new ArrayList<>();

        for (Map.Entry<String, Boolean> entry : expandedGroups.entrySet()) {
            String group = entry.getKey();
            boolean expanded = entry.getValue();

            newList.add(group);
            if (expanded) {
                for (AccountWithGroup acc : allAccounts) {
                    if (acc.groupName.equals(group)) {
                        newList.add(acc);
                    }
                }
            }
        }

        items.clear();
        items.addAll(newList);
        notifyDataSetChanged();
    }

    // -------------------- Adapter Core --------------------
    @Override
    public int getItemViewType(int position) {
        Object obj = items.get(position);
        if (obj instanceof String) return TYPE_HEADER;
        AccountWithGroup acc = (AccountWithGroup) obj;
        if ("card".equalsIgnoreCase (acc.groupType)) return TYPE_CARD;
        return TYPE_NORMAL;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_HEADER) {
            View v = inflater.inflate(R.layout.item_group_header, parent, false);
            return new HeaderVH(v);
        } else if (viewType == TYPE_CARD) {
            View v = inflater.inflate(R.layout.item_account_card, parent, false);
            return new CardVH(v);
        } else {
            View v = inflater.inflate(R.layout.item_account_normal, parent, false);
            return new NormalVH(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int type = getItemViewType(position);
        if (type == TYPE_HEADER) {
            ((HeaderVH) holder).bind((String) items.get(position));

        } else if (type == TYPE_CARD) {
            ((CardVH) holder).bind((AccountWithGroup) items.get(position));
        } else {
            ((NormalVH) holder).bind((AccountWithGroup) items.get(position));

        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // -------------------- ViewHolders --------------------
    class HeaderVH extends RecyclerView.ViewHolder {
        TextView tvGroupName;

        HeaderVH(View itemView) {
            super(itemView);
            tvGroupName = itemView.findViewById(R.id.tvGroupName);

        }
        void bind(String name) {
            tvGroupName.setText(name);
            itemView.setOnClickListener(v -> toggleGroup(name));
        }
    }
    class NormalVH extends RecyclerView.ViewHolder {
        TextView tvName, tvBalance;
        NormalVH(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvAccountName);
            tvBalance = itemView.findViewById(R.id.tvAmount);

        }
        void bind(AccountWithGroup acc) {
            tvName.setText(acc.accountName);
            tvBalance.setText(currencyFormat.format(acc.amount));

            if (acc.amount > 0) {
                tvBalance.setTextColor(Color.parseColor("#2196F3"));

            } else if (acc.amount < 0) {
                tvBalance.setTextColor(Color.parseColor("#E53935"));

            } else {
                tvBalance.setTextColor(Color.BLACK);
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onAccountClick(acc);
            });
        }
    }
    class CardVH extends RecyclerView.ViewHolder {
        TextView tvName, tvPayable, tvOutstanding;
        CardVH(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPayable = itemView.findViewById(R.id.tvBalancePayable);
            tvOutstanding = itemView.findViewById(R.id.tvOutstanding);
        }
        void bind(AccountWithGroup acc) {
            tvName.setText(acc.accountName);
            tvPayable.setText(currencyFormat.format(0));
            tvOutstanding.setText(currencyFormat.format(acc.amount));
            tvOutstanding.setTextColor(Color.parseColor("#2196F3"));

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onAccountClick(acc);
            });
        }
    }
}
