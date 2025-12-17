package com.fullstack.controller;


import java.util.Objects;

class Product {

    private long productId;

    private String productName;

    private double productPrice;

    public Product(long productId, String productName, double productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                '}';
    }

    // Equals and Hash code contract
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return productId == product.productId && Double.compare(productPrice, product.productPrice) == 0 && Objects.equals(productName, product.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, productName, productPrice);
    }
}


public class EqualsHashCodeContracts {

    static void main() {
        Product product1 = new Product(121, "HP LAPTOP", 98635.14);
        Product product2 = new Product(121, "HP LAPTOP", 98635.14);


        IO.println(product1.equals(product2));
        IO.println(product1.hashCode());
        IO.println(product2.hashCode());

        IO.println(product1.getProductName().equals(product2.getProductName()));

    }

}
