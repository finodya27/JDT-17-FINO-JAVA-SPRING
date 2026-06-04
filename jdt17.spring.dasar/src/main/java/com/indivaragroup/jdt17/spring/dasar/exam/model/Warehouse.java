package com.indivaragroup.jdt17.spring.dasar.exam.model;

public class Warehouse {
    private String warehouseName;
    private int stockQuantity;

    public Warehouse(String warehouseName, int stockQuantity) {
        this.warehouseName = warehouseName;
        this.stockQuantity = stockQuantity;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void reduceStock(int amount) {
        stockQuantity -= amount;
    }
}
