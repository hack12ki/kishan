package com.example.money_manager.Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.money_manager.R;
import com.example.money_manager.activity.RecyclerViewActivity;

public class MoreFragment extends Fragment {

    ImageView imgBackArrow,imgActionBarEnd1,imgActionBarEnd2;
    TextView txtActionBarTitle;
    RelativeLayout rlConfiguration,rlAccounts,rlPasscode,rlFeedback;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_more, container, false);

        imgBackArrow = view.findViewById(R.id.imgBackArrow);
        imgActionBarEnd1 = view.findViewById(R.id.imgActionBarEnd1);
        imgActionBarEnd2 = view.findViewById(R.id.imgActionBarEnd2);
        rlConfiguration = view.findViewById(R.id.rlConfiguration);
        rlAccounts = view.findViewById(R.id.rlAccounts);
        rlPasscode = view.findViewById(R.id.rlPasscode);
        rlFeedback = view.findViewById(R.id.rlFeedback);
        txtActionBarTitle = view.findViewById(R.id.txtActionBarTitle);

        imgBackArrow.setVisibility(View.GONE);
        imgActionBarEnd1.setVisibility(View.GONE);
        imgActionBarEnd2.setVisibility(View.GONE);

        txtActionBarTitle.setText("Settings");

        rlAccounts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent iMoreAccounts = new Intent(getContext(), RecyclerViewActivity.class);
                iMoreAccounts.putExtra("cameFrom","MoreAccounts");
                startActivity(iMoreAccounts);

            }
        });

        return view;
    }

}