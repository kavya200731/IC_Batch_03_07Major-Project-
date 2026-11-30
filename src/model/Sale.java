
package model;

import java.sql.Date;

public class Sale {

    private int saleId;
    private int customerId;
    private Date saleDate;
    private double totalAmount;
    private String paymentMode;

    public Sale(int saleId, int customerId, Date saleDate,
                double totalAmount, String paymentMode) {

        this.saleId = saleId;
        this.customerId = customerId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.paymentMode = paymentMode;
    }

    public int getSaleId() {
        return saleId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public Date getSaleDate() {
        return saleDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }
}
