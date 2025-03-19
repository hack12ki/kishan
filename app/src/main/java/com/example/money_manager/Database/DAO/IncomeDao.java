package com.example.money_manager.Database.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.money_manager.Database.entity.Income;

import java.util.List;

@Dao
public interface IncomeDao {

    @Query("SELECT * FROM Income")
    List<Income> getAllIncome();

    @Insert()
    void addIncome(Income income);

    @Update
    void updateIncome(Income income);

    @Delete
    void deleteIncome(Income income);
}
