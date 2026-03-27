package com.example.baitapquatrinh_b1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface HistoryDao {
    @Insert
    void insert(HistoryEntity history);

    @Query("SELECT * FROM history ORDER BY id DESC")
    List<HistoryEntity> getAllHistory();
}
