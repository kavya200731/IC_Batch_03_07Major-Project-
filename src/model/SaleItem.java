
package model;

public class SaleItem {

    private int saleItemId;
    private int saleId;
    private int productId;
    private int quantity;
    private double price;
    private double subtotal;

    public SaleItem(int saleItemId, int saleId,
                    int productId, int quantity,
                    double price) {

        this.saleItemId = saleItemId;
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = quantity * price;
    }

    public int getSaleItemId() {
        return saleItemId;
    }

    public int getSaleId() {
        return saleId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
