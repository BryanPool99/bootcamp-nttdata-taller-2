package com.demo.example.cars.exception;

public class CarNotFoundException extends RuntimeException {
    public CarNotFoundException(String id) {
        super("No existe auto con id: " + id);
    }
}
