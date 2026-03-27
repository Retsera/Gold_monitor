package com.example.baitapquatrinh_b1.network;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class GoldResponse {
    @SerializedName("success")
    public boolean success;
    
    @SerializedName("base")
    public String base;
    
    @SerializedName("timestamp")
    public long timestamp;
    
    @SerializedName("rates")
    public Map<String, Double> rates;
}
