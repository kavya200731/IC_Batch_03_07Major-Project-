
package model;

import java.sql.Date;

public class StockHistory {

    private int historyId;
    private int productId;
    private String changeType;
    private int quantity;
    private Date changeDate;

    public StockHistory(int historyId, int productId,
                        String changeType, int quantity,
                        Date changeDate) {

        this.historyId = historyId;
        this.productId = productId;
        this.changeType = changeType;
        this.quantity = quantity;
        this.changeDate = changeDate;
    }

    public int getHistoryId() {
        return historyId;
    }

    public int getProductId() {
        return productId;
    }

    public String getChangeType() {
        return changeType;
    }

    public int getQuantity() {
        return quantity;
    }

    public Date getChangeDate() {
        return changeDate;
    }
}
