package za.ac.cput.ordersystem.domain;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    private String productId;

    private String productName;
    private double price;
    private int stockQuantity;

    protected Product() {}

    private Product(Builder builder) {
        this.productId = builder.productId;
        this.productName = builder.productName;
        this.price = builder.price;
        this.stockQuantity = builder.stockQuantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity > stockQuantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        this.stockQuantity -= quantity;
    }

    public void increaseStock(int quantity) {
        this.stockQuantity += quantity;
    }

    public static class Builder {
        private String productId;
        private String productName;
        private double price;
        private int stockQuantity;

        public Builder productId(String productId) {
            this.productId = productId;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder price(double price) {
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative");
            }
            this.price = price;
            return this;
        }

        public Builder stockQuantity(int stockQuantity) {
            if (stockQuantity < 0) {
                throw new IllegalArgumentException("Stock cannot be negative");
            }
            this.stockQuantity = stockQuantity;
            return this;
        }

        public Product build() {
            if (productId == null || productName == null) {
                throw new IllegalStateException("Product must have id and name");
            }
            return new Product(this);
        }
    }
}
