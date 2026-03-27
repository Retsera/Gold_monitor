package com.example.baitapquatrinh_b1.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "history")
public class HistoryEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String date;
    public String goldType;
    public double amount;
    public String resultVnd;

    public HistoryEntity(String date, String goldType, double amount, String resultVnd) {
        this.date = date;
        this.goldType = goldType;
        this.amount = amount;
        this.resultVnd = resultVnd;
    }
}
