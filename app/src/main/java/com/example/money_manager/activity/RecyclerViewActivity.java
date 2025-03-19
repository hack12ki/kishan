package com.example.money_manager.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.money_manager.Adapter.NormalRVAdapter;
import com.example.money_manager.Models.RecyclerViewNormal;
import com.example.money_manager.R;

import java.util.ArrayList;
import java.util.Arrays;

public class RecyclerViewActivity extends AppCompatActivity implements NormalRVAdapter.SelectedDataListener {

    TextView txtActionBarTitle;
    ImageView imgBackArrow,imgActionBarEnd1,imgActionBarEnd2;
    RecyclerView recyclerView;
    int selectedData = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        init();

        Intent intent = getIntent();
        String cameFrom = intent.getExtras().getString("cameFrom");

        if(cameFrom.equals("Repeat")){
            FromRepeat();
        }
        else if(cameFrom.equals("MoreAccounts")){
            FromMoreAccounts();
        }


        imgBackArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RecyclerViewActivity.super.onBackPressed();
            }
        });

    }
    private void init() {
        imgBackArrow = findViewById(R.id.imgBackArrow);
        txtActionBarTitle = findViewById(R.id.txtActionBarTitle);
        imgActionBarEnd1 = findViewById(R.id.imgActionBarEnd1);
        imgActionBarEnd2 = findViewById(R.id.imgActionBarEnd2);
        recyclerView = findViewById(R.id.recyclerView);
    }

    private void FromRepeat(){

        txtActionBarTitle.setText("Repeat");
        imgActionBarEnd1.setVisibility(View.GONE);
        imgActionBarEnd2.setVisibility(View.GONE);

        ArrayList<String> tempRepeat = new ArrayList<>(Arrays.asList(getResources().getStringArray(R.array.repeatItems)));
        ArrayList<RecyclerViewNormal> repeatItems = new ArrayList<>();

        for(int i = 0;i<tempRepeat.size();i++){
            repeatItems.add(new RecyclerViewNormal("",tempRepeat.get(i),""));
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        NormalRVAdapter adapter = new NormalRVAdapter(getApplicationContext(), repeatItems, (NormalRVAdapter.SelectedDataListener) this,"Repeat");
        recyclerView.setAdapter(adapter);


    }
    @Override
    public void onItemSelected(int data) {
        selectedData = data;
        onBackPressed();
    }

    private void FromMoreAccounts() {
        txtActionBarTitle.setText("Accounts");
        imgActionBarEnd1.setVisibility(View.GONE);
        imgActionBarEnd2.setVisibility(View.GONE);

        ArrayList<RecyclerViewNormal> moreAccountsItems = new ArrayList<>();
        moreAccountsItems.add(new RecyclerViewNormal("","Account Group",""));
        moreAccountsItems.add(new RecyclerViewNormal("","Account Setting",""));
        moreAccountsItems.add(new RecyclerViewNormal("","Deleted account group",""));
        moreAccountsItems.add(new RecyclerViewNormal("","Deleted account",""));
        moreAccountsItems.add(new RecyclerViewNormal("","Transfer-Expense setting",""));
        moreAccountsItems.add(new RecyclerViewNormal("","Card expenses display config","At the time"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        NormalRVAdapter adapter = new NormalRVAdapter(getApplicationContext(), moreAccountsItems, (NormalRVAdapter.SelectedDataListener) this,"MoreAccounts");
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onBackPressed() {

        if(selectedData != -1){
            Intent intent = new Intent();
            intent.putExtra("selected_repeat",selectedData);
            setResult(RESULT_OK,intent);
        }
        super.onBackPressed();
    }
}