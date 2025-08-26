package com.atul.entity;

public class ProductVO {

    private String productName;
    private String productDes;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDes() {
        return productDes;
    }

    public void setProductDes(String productDes) {
        this.productDes = productDes;
    }

    @Override
    public String toString() {
        return "ProductVO [productName=" + productName + ", productDes=" + productDes + "]";
    }

}
