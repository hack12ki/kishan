package com.example.money_manager.Database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.money_manager.Database.DAO.ExpenseDao;
import com.example.money_manager.Database.DAO.IncomeDao;
import com.example.money_manager.Database.DAO.TransactionDao;
import com.example.money_manager.Database.DAO.TransferDao;
import com.example.money_manager.Database.entity.Expense;
import com.example.money_manager.Database.entity.Income;
import com.example.money_manager.Database.entity.Transaction;
import com.example.money_manager.Database.entity.Transfer;

@androidx.room.Database(entities = {Income.class, Expense.class, Transfer.class, Transaction.class}, exportSchema = false, version = 5)
public abstract class MyDatabase extends RoomDatabase {

    private static final String DB_NAME = "Money_Manager_Database";

    private static MyDatabase instance;

    public static synchronized MyDatabase getDb(Context context){
        if(instance == null){
            instance = Room.databaseBuilder(context,MyDatabase.class,DB_NAME)
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }

        return instance;
    }


    public abstract IncomeDao incomeDao();
    public abstract ExpenseDao expenseDao();
    public abstract TransferDao transferDao();

    public abstract TransactionDao transactionDao();

    @Override
    public void clearAllTables() {
    }
    @NonNull
    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(@NonNull DatabaseConfiguration databaseConfiguration) {
        return null;
    }

    @NonNull
    @Override
    protected InvalidationTracker createInvalidationTracker() {
        return null;
    }
}
