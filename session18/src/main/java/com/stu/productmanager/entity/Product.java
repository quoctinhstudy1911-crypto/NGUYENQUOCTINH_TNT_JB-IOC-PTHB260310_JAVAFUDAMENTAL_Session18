package com.stu.productmanager.entity;

import java.time.LocalDate;

public class Product {
    private Integer productId;
    private String productName;
    private float productPrice;
    private String productTitle;
    private LocalDate productCreate;
    private String productCatalog;
    private Boolean productStatus;

    public Product() {
    }

    public Product(String productName, float productPrice, String productTitle,
                   LocalDate productCreate, String productCatalog, Boolean productStatus) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreate = productCreate;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public LocalDate getProductCreate() {
        return productCreate;
    }

    public void setProductCreate(LocalDate productCreate) {
        this.productCreate = productCreate;
    }

    public String getProductCatalog() {
        return productCatalog;
    }

    public void setProductCatalog(String productCatalog) {
        this.productCatalog = productCatalog;
    }

    public Boolean getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(Boolean productStatus) {
        this.productStatus = productStatus;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", productTitle='" + productTitle + '\'' +
                ", productCreate=" + productCreate +
                ", productCatalog='" + productCatalog + '\'' +
                ", productStatus=" + productStatus +
                '}';
    }
}