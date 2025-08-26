package com.atul.entity;

public class ProductDTO {

    private Long id;
    private String productName;
    private String productDes;

    public String getProductName() {
        return productName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
        return "ProductDTO [id=" + id + ", productName=" + productName + ", productDes=" + productDes + "]";
    }

}
