package com.inventoryservice.ExHandlerInventory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.inventoryservice.ExHandlerInventory.InsufficientStockException;
@ControllerAdvice
public class ExHandlerInv {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return new ResponseEntity<>("Ocurrio un error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<String> handleInsufficientStockException(InsufficientStockException e) {
        return new ResponseEntity<>("Error de stock: " + e.getMessage(), HttpStatus.BAD_REQUEST);
    }
    
    

}
