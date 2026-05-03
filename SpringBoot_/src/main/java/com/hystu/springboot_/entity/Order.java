package com.hystu.springboot_.entity;

public class Order {

    private Long id;
    private String productName;
    private int quantity;
    private String factoryName; // 改为 factoryName

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getFactoryName() { // 修改 getter 方法
        return factoryName;
    }

    public void setFactoryName(String factoryName) { // 修改 setter 方法
        this.factoryName = factoryName;
    }
}
