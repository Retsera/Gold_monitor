package com.example.baitapquatrinh_b1.model;

public class GoldPrice {
    private String type;
    private double buyPrice;
    private double sellPrice;
    private String unit;

    public GoldPrice(String type, double buyPrice, double sellPrice, String unit) {
        this.type = type;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.unit = unit;
    }

    public String getType() { return type; }
    public double getBuyPrice() { return buyPrice; }
    public double getSellPrice() { return sellPrice; }
    public String getUnit() { return unit; }
}
