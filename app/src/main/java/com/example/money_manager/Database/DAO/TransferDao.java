package com.example.money_manager.Database.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.money_manager.Database.entity.Transfer;

import java.util.List;

@Dao
public interface TransferDao {

    @Query("SELECT * FROM transfer")
    List<Transfer> getAllTransfer();

    @Insert
    void addTransfer(Transfer transfer);

    @Update
    void updateTransfer(Transfer transfer);

    @Delete
    void deleteTransfer(Transfer transfer);
}
