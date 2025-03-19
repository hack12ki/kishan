package com.example.money_manager.Database.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.money_manager.Database.entity.Transaction;

import java.util.List;

@Dao
public interface TransactionDao {

    @Query("SELECT * FROM `transaction`")
    List<Transaction> getAllTransaction();

    @Query("SELECT * FROM `transaction` WHERE dateTime>=:start AND dateTime<:end ORDER BY datetime")
    List<Transaction> getTransaction(long start,long end);

    @Query("SELECT SUM(amount) FROM `transaction` WHERE type=0 AND dateTime>=:start AND dateTime<=:end")
    double getIncome(long start,long end);

    @Query("SELECT SUM(amount) FROM `transaction` WHERE type=1 AND dateTime>=:start AND dateTime<=:end")
    double getExpense(long start,long end);

    @Insert
    void addTransaction(Transaction transaction);

    @Update
    void updateTransaction(Transaction transaction);

    @Delete
    void  deleteTransaction(Transaction transaction);
}
