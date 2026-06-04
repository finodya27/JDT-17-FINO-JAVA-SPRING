package com.indivaragroup.jdt17.spring.dasar.exam;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;

public class DistributionService {

    private Warehouse warehouse;
    private Sales sales1;
    private Sales sales2;
    private Sales sales3;
    private Sales sales4;
    private Sales sales5;

    public DistributionService(Warehouse warehouse, Sales sales1, Sales sales2, Sales sales3, Sales sales4, Sales sales5) {
        this.warehouse = warehouse;
        this.sales1 = sales1;
        this.sales2 = sales2;
        this.sales3 = sales3;
        this.sales4 = sales4;
        this.sales5 = sales5;
    }
    public void distributeSales() {
        printSales(sales1);
        printSales(sales2);
        printSales(sales3);
        printSales(sales4);
        printSales(sales5);
        System.out.println("Remaining Stock Main Warehouse: " + warehouse.getStockQuantity());
    }
    private void printSales(Sales sales) {
        warehouse.reduceStock(50);
        System.out.println("Distribution Sales: " + sales.getName() +
                ", Region: " + sales.getRegion() +
                ", Vehicle: " + sales.getVehicleType() +
                ", Warehouse: " + warehouse.getWarehouseName() +
                ", Stock: " + warehouse.getStockQuantity());
    }

}
