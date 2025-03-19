package com.example.money_manager.activity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.money_manager.Database.entity.Transaction;
import com.example.money_manager.Model;
import com.example.money_manager.R;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

public class TransEntryActivity extends AppCompatActivity implements View.OnClickListener, View.OnFocusChangeListener, PopupMenu.OnMenuItemClickListener {


    final static int TRANS_TYPE_REPEAT = 0;
    final static int TRANS_TYPE_INSTALLMENT = 1;
    final static int TRANS_TYPE_NONE = 2;
    final static int TRANS_TYPE_INCOME = 0;
    final static int TRANS_TYPE_EXPENSE = 1;
    final static int TRANS_TYPE_TRANSFER = 2;
    ImageView imgBackArrow, imgActionBarEnd1, imgActionBarEnd2, imgRepeatInstallment, imgCamera, btnFeesClose;
    TextView txtActionBarTitle, txtTabIncome, txtTabExpense, txtTabTransfer, txtDate, txtTime, btnSave, btnContinue, txtRepeatInstallment, btnFees;
    View lineActionBar, lineDate, lineTime, lineAmount, lineFees, lineCategory, lineAccount, lineNote, lineFrom, lineTo, lineDescription;
    EditText edtAmount, edtFees, edtCategory, edtAccount, edtNote, edtFrom, edtTo, edtDescription;
    LinearLayout llInputFees, llInputAccount, llInputCategory, llInputFrom, llInputTo, llRepInst;
    int selectedTrans, selectedReptInstID = TRANS_TYPE_NONE;
    int selectedReptInst = 0;
    PopupMenu popupMenu;
    Calendar selectedCalendar;
    Model model;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trans_entry);

        init();

    }

    private void init() {
        imgBackArrow = findViewById(R.id.imgBackArrow);
        imgActionBarEnd1 = findViewById(R.id.imgActionBarEnd1);
        imgActionBarEnd2 = findViewById(R.id.imgActionBarEnd2);
        txtActionBarTitle = findViewById(R.id.txtActionBarTitle);
        lineActionBar = findViewById(R.id.lineActionBar);

        txtTabIncome = findViewById(R.id.txtTabIncome);
        txtTabExpense = findViewById(R.id.txtTabExpense);
        txtTabTransfer = findViewById(R.id.txtTabTransfer);

        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);
        llRepInst = findViewById(R.id.llRepInst);
        imgRepeatInstallment = findViewById(R.id.imgRepeatInstallment);
        txtRepeatInstallment = findViewById(R.id.txtRepeatInstallment);
        edtAmount = findViewById(R.id.edtAmount);
        edtFees = findViewById(R.id.edtFees);
        edtCategory = findViewById(R.id.edtCategory);
        edtAccount = findViewById(R.id.edtAccount);
        edtNote = findViewById(R.id.edtNote);
        edtFrom = findViewById(R.id.edtFrom);
        edtTo = findViewById(R.id.edtTo);

        lineDate = findViewById(R.id.lineDate);
        lineTime = findViewById(R.id.lineTime);
        lineAmount = findViewById(R.id.lineAmount);
        lineFees = findViewById(R.id.lineFees);
        lineCategory = findViewById(R.id.lineCategory);
        lineAccount = findViewById(R.id.lineAccount);
        lineFrom = findViewById(R.id.lineFrom);
        lineTo = findViewById(R.id.lineTo);
        lineNote = findViewById(R.id.lineNote);
        lineDescription = findViewById(R.id.lineDescription);

        llInputFees = findViewById(R.id.llInputFees);
        llInputAccount = findViewById(R.id.llInputAccount);
        llInputCategory = findViewById(R.id.llInputCategory);
        llInputFrom = findViewById(R.id.llInputFrom);
        llInputTo = findViewById(R.id.llInputTo);

        edtDescription = findViewById(R.id.edtDescription);
        imgCamera = findViewById(R.id.imgCamera);

        btnFees = findViewById(R.id.btnFees);
        btnFeesClose = findViewById(R.id.btnFeesClose);
        btnSave = findViewById(R.id.btnSave);
        btnContinue = findViewById(R.id.btnContinue);

        imgActionBarEnd2.setVisibility(View.GONE);
        lineActionBar.setVisibility(View.GONE);
        imgActionBarEnd1.setImageResource(R.drawable.bookmark);
        txtActionBarTitle.setText("Income");

        imgBackArrow.setOnClickListener(this);
        txtTabIncome.setOnClickListener(this);
        txtTabExpense.setOnClickListener(this);
        txtTabTransfer.setOnClickListener(this);
        txtDate.setOnClickListener(this);
        txtTime.setOnClickListener(this);
        llRepInst.setOnClickListener(this);
        btnSave.setOnClickListener(this);
        btnFees.setOnClickListener(this);
        btnFeesClose.setOnClickListener(this);

        txtDate.setOnFocusChangeListener(this);
        txtTime.setOnFocusChangeListener(this);
        edtAmount.setOnFocusChangeListener(this);
        edtFees.setOnFocusChangeListener(this);
        edtCategory.setOnFocusChangeListener(this);
        edtAccount.setOnFocusChangeListener(this);
        edtFrom.setOnFocusChangeListener(this);
        edtTo.setOnFocusChangeListener(this);
        edtNote.setOnFocusChangeListener(this);
        edtDescription.setOnFocusChangeListener(this);

        selectedCalendar = Calendar.getInstance();

        model = new Model(this);

        LocalDateTime cur = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            cur = LocalDateTime.now();
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy (EEE)");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

            String today = cur.format(dateFormatter);
            String curTime = cur.format(timeFormatter);

            txtDate.setText(today);
            txtTime.setText(curTime);
        }

        selectedTrans = 0;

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


    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.imgBackArrow) {
            TransEntryActivity.super.onBackPressed();
        }
        else if (id == R.id.txtTabIncome) {
            selectedTrans = TRANS_TYPE_INCOME;
            txtTabIncome.setBackground(getResources().getDrawable(R.drawable.rectangle_border_blue, null));
            txtTabIncome.setTextColor(getColor(R.color.blue));

            txtTabExpense.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabExpense.setTextColor(getColor(R.color.grey));

            txtTabTransfer.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabTransfer.setTextColor(getColor(R.color.grey));

            imgCamera.setColorFilter(getColor(R.color.blue));
            btnSave.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.blue)));

            if (selectedReptInstID == TRANS_TYPE_INSTALLMENT) {
                selectedReptInstID = TRANS_TYPE_NONE;
                selectedReptInst = 0;
            }
            setRepInstTheme(getCurColor());

            btnFees.setVisibility(View.GONE);
            llInputFees.setVisibility(View.GONE);
            llInputAccount.setVisibility(View.VISIBLE);
            llInputCategory.setVisibility(View.VISIBLE);
            llInputFrom.setVisibility(View.GONE);
            llInputTo.setVisibility(View.GONE);

            edtAmount.requestFocus();

        }
        else if (id == R.id.txtTabExpense) {
            selectedTrans = TRANS_TYPE_EXPENSE;
            txtTabIncome.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabIncome.setTextColor(getColor(R.color.grey));

            txtTabExpense.setBackground(getResources().getDrawable(R.drawable.rectangle_border_orange, null));
            txtTabExpense.setTextColor(getColor(R.color.orange));

            txtTabTransfer.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabTransfer.setTextColor(getColor(R.color.grey));

            imgCamera.setColorFilter(getColor(R.color.orange));
            btnSave.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.orange)));

            setRepInstTheme(getCurColor());

            btnFees.setVisibility(View.GONE);
            llInputFees.setVisibility(View.GONE);
            llInputAccount.setVisibility(View.VISIBLE);
            llInputCategory.setVisibility(View.VISIBLE);
            llInputFrom.setVisibility(View.GONE);
            llInputTo.setVisibility(View.GONE);

            edtAmount.requestFocus();

        }
        else if (id == R.id.txtTabTransfer) {
            selectedTrans = TRANS_TYPE_TRANSFER;
            txtTabIncome.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabIncome.setTextColor(getColor(R.color.grey));

            txtTabExpense.setBackground(getResources().getDrawable(R.drawable.rectangle_border_filled, null));
            txtTabExpense.setTextColor(getColor(R.color.grey));

            txtTabTransfer.setBackground(getResources().getDrawable(R.drawable.rectangle_border_black, null));
            txtTabTransfer.setTextColor(getColor(R.color.offBlack));

            imgCamera.setColorFilter(getColor(R.color.offBlack));
            btnSave.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.offBlack)));

            if (selectedReptInstID == TRANS_TYPE_INSTALLMENT) {
                selectedReptInstID = TRANS_TYPE_NONE;
                selectedReptInst = 0;
            }
            setRepInstTheme(getCurColor());

            btnFees.setVisibility(View.VISIBLE);
            llInputFees.setVisibility(View.GONE);
            llInputAccount.setVisibility(View.GONE);
            llInputCategory.setVisibility(View.GONE);
            llInputFrom.setVisibility(View.VISIBLE);
            llInputTo.setVisibility(View.VISIBLE);

            edtAmount.requestFocus();

        }
        else if (id == R.id.txtDate) {

            DatePickerDialog datePickerDialog = new DatePickerDialog(TransEntryActivity.this,
                    R.style.CustomDialog, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int year, int month, int date) {

                    selectedCalendar.set(year, month, date);
                    selectedCalendar.getTime();

                    SimpleDateFormat sdf = new SimpleDateFormat("E", Locale.getDefault());
                    String dayOFWeek = sdf.format(selectedCalendar.getTime());

                    String selectedDate = String.format("%02d/%02d/%02d (%s)", date, month + 1, year, dayOFWeek);
                    txtDate.setText(selectedDate);
                }
            }, selectedCalendar.get(Calendar.YEAR), selectedCalendar.get(Calendar.MONTH), selectedCalendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();

        }
        else if (id == R.id.txtTime) {

            TimePickerDialog timePickerDialog = new TimePickerDialog(TransEntryActivity.this,
                    R.style.CustomDialog, new TimePickerDialog.OnTimeSetListener() {
                @Override
                public void onTimeSet(TimePicker timePicker, int hour, int minute) {
                    selectedCalendar.set(selectedCalendar.get(Calendar.YEAR), selectedCalendar.get(Calendar.MONTH),
                            selectedCalendar.get(Calendar.DAY_OF_MONTH), hour, minute);

                    String am_pm = "am";
                    int hour12 = hour % 12;
                    if (hour >= 12)
                        am_pm = "pm";
                    if (hour12 == 0)
                        hour12 = 12;

                    String selectedTime = String.format("%02d:%02d %s", hour12, minute, am_pm);
                    txtTime.setText(selectedTime);
                }
            }, selectedCalendar.get(Calendar.HOUR_OF_DAY), selectedCalendar.get(Calendar.MINUTE), false);
            timePickerDialog.show();

        }
        else if (id == R.id.llRepInst) {

            popupMenu = new PopupMenu(TransEntryActivity.this, llRepInst, Gravity.LEFT, 0, R.style.PopupMenu);
            popupMenu.getMenuInflater().inflate(R.menu.rep_inst_menu, popupMenu.getMenu());

            if (selectedReptInstID == TRANS_TYPE_NONE) {
                popupMenu.getMenu().getItem(TRANS_TYPE_NONE).setVisible(false);
            }

            switch (selectedTrans) {
                case TRANS_TYPE_INCOME:
                    popupMenu.getMenu().getItem(TRANS_TYPE_INSTALLMENT).setVisible(false);
                    if (selectedReptInstID == TRANS_TYPE_NONE) {
                        Intent iRepeat = new Intent(TransEntryActivity.this, RecyclerViewActivity.class);
                        iRepeat.putExtra("cameFrom", "Repeat");
                        startActivityForResult(iRepeat, TRANS_TYPE_REPEAT);
                    } else {
                        popupMenu.show();
                    }
                    break;
                case TRANS_TYPE_EXPENSE:
                    if (selectedReptInstID == TRANS_TYPE_NONE) {
                        popupMenu.getMenu().getItem(TRANS_TYPE_NONE).setVisible(false);
                        popupMenu.show();
                    } else {
                        popupMenu.show();
                    }
                    break;
                case TRANS_TYPE_TRANSFER:
                    popupMenu.getMenu().getItem(TRANS_TYPE_INSTALLMENT).setVisible(false);
                    if (selectedReptInstID == TRANS_TYPE_NONE) {
                        Intent iRepeat = new Intent(TransEntryActivity.this, RecyclerViewActivity.class);
                        iRepeat.putExtra("cameFrom", "Repeat");
                        startActivityForResult(iRepeat, TRANS_TYPE_REPEAT);
                    } else {
                        popupMenu.show();
                    }
            }
            popupMenu.setOnMenuItemClickListener(this);
        }
        else if (id == R.id.btnFees) {
            llInputFees.setVisibility(View.VISIBLE);
            btnFees.setVisibility(View.GONE);
        }
        else if (id == R.id.btnFeesClose) {
            llInputFees.setVisibility(View.GONE);
            btnFees.setVisibility(View.VISIBLE);
        }
        else if (id == R.id.btnSave) {

            saveData();

        }
    }

    private void saveData() {
        long timeStamp = selectedCalendar.getTimeInMillis();
        double amount = Double.parseDouble(edtAmount.getText().toString().isEmpty() ? "0" : edtAmount.getText().toString());
        double fee = Double.parseDouble(edtFees.getText().toString().isEmpty() ? "0" : edtAmount.getText().toString());
        String category = edtCategory.getText().toString().isEmpty() ? "" : edtCategory.getText().toString();
        String subCategory = edtCategory.getText().toString().isEmpty() ? "" : edtCategory.getText().toString();
        String account = edtAccount.getText().toString().isEmpty() ? "" : edtAccount.getText().toString();
        String from = edtFrom.getText().toString().isEmpty() ? "" : edtFrom.getText().toString();
        String to = edtTo.getText().toString().isEmpty() ? "" : edtTo.getText().toString();
        String note = edtNote.getText().toString().isEmpty() ? "" : edtNote.getText().toString();
        String description = edtDescription.getText().toString().isEmpty() ? "" : edtDescription.getText().toString();
        String image1 = "";
        String image2 = "";
        String image3 = "";

        if (amount == 0) {
            showToast("Please enter valid Amount");
        } else {
            switch (selectedTrans) {
                case TRANS_TYPE_INCOME:
                    if (category.isEmpty()) {
                        Toast.makeText(this, "Please select Category", Toast.LENGTH_SHORT).show();
                    } else if (account.isEmpty()) {
                        Toast.makeText(this, "Please select Account", Toast.LENGTH_SHORT).show();
                    } else {
                        saveTransaction(new Transaction(TRANS_TYPE_INCOME, timeStamp, selectedReptInstID,selectedReptInst,
                                amount, 0, "", "", category, subCategory, account, note, description, image1, image2, image3));
//                            myDatabase.incomeDao().addIncome(new Income(timeStamp,selectedReptInst,amount,category,subCategory
//                                    ,account,note,description,image1,image2,image3));
                        onBackPressed();
                    }
                    break;
                case TRANS_TYPE_EXPENSE:
                    if (category.isEmpty()) {
                        Toast.makeText(this, "Please select Category", Toast.LENGTH_SHORT).show();
                    } else if (account.isEmpty()) {
                        Toast.makeText(this, "Please select Account", Toast.LENGTH_SHORT).show();
                    } else {
                        saveTransaction(new Transaction(TRANS_TYPE_EXPENSE, timeStamp, selectedReptInstID,selectedReptInst,
                                amount, 0, "", "", category, subCategory, account, note, description, image1, image2, image3));
//                            myDatabase.expenseDao().addExpense(new Expense(timeStamp,selectedReptInstID,selectedReptInst,
//                                    amount,category,subCategory, account,note,description,image1,image2,image3));
                        onBackPressed();
                    }
                    break;
                case TRANS_TYPE_TRANSFER:
                    if (from.isEmpty()) {
                        Toast.makeText(this, "Please select Category", Toast.LENGTH_SHORT).show();
                    } else if (to.isEmpty()) {
                        Toast.makeText(this, "Please select Account", Toast.LENGTH_SHORT).show();
                    } else {
                        saveTransaction(new Transaction(TRANS_TYPE_TRANSFER, timeStamp, selectedReptInstID,selectedReptInst,
                                amount, fee, from, to, "", "", account, note, description, image1, image2, image3));
//                            myDatabase.transferDao().addTransfer(new Transfer(timeStamp,selectedReptInst,amount,fee,
//                                    from,to,note,description,image1,image2,image3));
                        onBackPressed();
                    }
            }

        }


    }

    public void onBackPressed(){
        super.onBackPressed();
    }

    private void saveTransaction( Transaction transaction) {
        model.addTransaction(transaction);
    }

    private void showToast(String s) {
        Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onFocusChange(View view, boolean b) {
        int id = view.getId();

        if (id == R.id.edtAmount) {
            changeEdtTheme(lineAmount, b);
        } else if (id == R.id.edtCategory) {
            changeEdtTheme(lineCategory, b);
        } else if (id == R.id.edtFrom) {
            changeEdtTheme(lineFrom, b);
        } else if (id == R.id.edtTo) {
            changeEdtTheme(lineTo, b);
        } else if (id == R.id.edtAccount) {
            changeEdtTheme(lineAccount, b);
        } else if (id == R.id.edtNote) {
            changeEdtTheme(lineNote, b);
        } else if (id == R.id.edtDescription) {
            changeEdtTheme(lineDescription, b);
        } else if (id == R.id.txtDate) {
            changeEdtTheme(lineDate, b);
        } else if (id == R.id.txtTime) {
            changeEdtTheme(lineTime, b);
        }
    }

    @Override
    public boolean onMenuItemClick(MenuItem menuItem) {
        int opt_id = menuItem.getItemId();

        if (opt_id == R.id.opt_repeat) {
            Intent iRepeat = new Intent(TransEntryActivity.this, RecyclerViewActivity.class);
            iRepeat.putExtra("cameFrom", "Repeat");
            startActivityForResult(iRepeat, TRANS_TYPE_REPEAT);
            return true;
        } else if (opt_id == R.id.opt_installment) {
            Intent iInstallment = new Intent(TransEntryActivity.this, AddActivity.class);
            iInstallment.putExtra("cameFrom", "MonthlyInstallment");
            startActivityForResult(iInstallment, TRANS_TYPE_INSTALLMENT);
            return true;
        } else if (opt_id == R.id.opt_cancel) {
            selectedReptInstID = TRANS_TYPE_NONE;
            selectedReptInst = 0;
            setRepInstTheme(R.color.grey);
            return true;
        }


        return false;
    }

    private void changeEdtTheme(View view, boolean set) {
        if (!set) {
            view.setBackgroundResource(R.color.stroke);
            return;
        }
        view.setBackgroundResource(getCurColor());
    }

    int getCurColor() {
        switch (selectedTrans) {
            case TRANS_TYPE_INCOME:
                return R.color.blue;
            case TRANS_TYPE_EXPENSE:
                return R.color.orange;
            default:
                return R.color.offBlack;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == TRANS_TYPE_REPEAT) {

            if (resultCode == RESULT_OK) {


                selectedReptInst = data.getIntExtra("selected_repeat", 0);
                Log.d("TAG", "onActivityResult: " + selectedReptInst);

                if (selectedReptInst == 0) {
                    selectedReptInstID = TRANS_TYPE_NONE;
                    setRepInstTheme(R.color.grey);
                } else {
                    selectedReptInstID = TRANS_TYPE_REPEAT;
                    setRepInstTheme(getCurColor());
                }
            }

        } else if (requestCode == TRANS_TYPE_INSTALLMENT) {
            if (resultCode == RESULT_OK) {
                selectedReptInstID = TRANS_TYPE_INSTALLMENT;
                selectedReptInst = data.getIntExtra("selected_installment", 0);
                setRepInstTheme(getCurColor());
            }
        }
        Log.d("TAG", "onActivityResult: finished");
        super.onActivityResult(requestCode, resultCode, data);
    }

    void setRepInstTheme(int color) {
        if (selectedReptInst == 0) {
            color = R.color.grey;
            txtRepeatInstallment.setText("Rep/Inst.");
        } else {
            if (selectedReptInstID == TRANS_TYPE_REPEAT) {
                String[] tempRepeat = getResources().getStringArray(R.array.repeatItems);
                txtRepeatInstallment.setText(tempRepeat[selectedReptInst]);
            } else if (selectedReptInstID == TRANS_TYPE_INSTALLMENT) {
                txtRepeatInstallment.setText(selectedReptInst + " Months");

            }
        }
        txtRepeatInstallment.setTextColor(getResources().getColor(color));
        imgRepeatInstallment.setColorFilter(getResources().getColor(color));
    }

}