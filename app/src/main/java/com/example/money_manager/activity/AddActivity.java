package com.example.money_manager.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.money_manager.R;

public class AddActivity extends AppCompatActivity implements View.OnClickListener{

    final static String FROM_MONTHLY_INSTALLMENT = "MonthlyInstallment";
    EditText edtMonthlyInstallment;
    TextView txtActionBarTitle,btnSave;
    ImageView imgBackArrow,imgActionBarEnd1,imgActionBarEnd2;
    String cameFrom ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        init();

        Intent intent = getIntent();
        cameFrom = intent.getExtras().getString("cameFrom");

        switch (cameFrom){
            case FROM_MONTHLY_INSTALLMENT:
                FromMonthlyInstallment();
                break;
        }


    }

    void init(){
        edtMonthlyInstallment = findViewById(R.id.edtMonthlyInstallment);
        txtActionBarTitle = findViewById(R.id.txtActionBarTitle);
        imgBackArrow = findViewById(R.id.imgBackArrow);
        imgActionBarEnd1 = findViewById(R.id.imgActionBarEnd1);
        imgActionBarEnd2 = findViewById(R.id.imgActionBarEnd2);
        btnSave = findViewById(R.id.btnSave);

        imgBackArrow.setOnClickListener(this);
        btnSave.setOnClickListener(this);
    }
    private void FromMonthlyInstallment() {
        txtActionBarTitle.setText("Installment");
        imgActionBarEnd1.setVisibility(View.GONE);
        imgActionBarEnd2.setVisibility(View.GONE);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (v instanceof EditText) {
                Rect outRect = new Rect();
                v.getGlobalVisibleRect(outRect);
                if (!outRect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    v.clearFocus();
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if(id == R.id.imgBackArrow){
            super.onBackPressed();
        }
        else if(id == R.id.btnSave){
            if(cameFrom.equals(FROM_MONTHLY_INSTALLMENT)){
                String edtText = "";
                edtText = edtMonthlyInstallment.getText().toString();

                if(edtText.isEmpty()){
                    Toast.makeText(this, "Please enter number of Months", Toast.LENGTH_SHORT).show();
                }
                else{
                    int months = Integer.parseInt(edtText);
                    Log.d("####", "onClick: error");
                    if(months <2){
                        Toast.makeText(this, "Please enter at least 2 months", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Intent iResult = new Intent();
                        iResult.putExtra("selected_installment",Integer.valueOf(edtText));
                        setResult(RESULT_OK,iResult);
                        super.onBackPressed();
                    }
                }
            }
        }
    }
}