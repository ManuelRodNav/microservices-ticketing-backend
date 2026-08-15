package com.inventoryservice.ExHandlerInventory;
import java.util.Date;

public class InsufficientStockException  extends RuntimeException {
    private String message;
    private long avaibleStock;
    private Date timestamp;
    public InsufficientStockException(String message, long avaibleStock) {
        this.message = message;
        this.avaibleStock = avaibleStock;
        this.timestamp = new Date();
    }
}
