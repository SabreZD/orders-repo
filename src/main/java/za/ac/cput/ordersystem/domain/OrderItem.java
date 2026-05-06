package za.ac.cput.ordersystem.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity
public class OrderItem {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;

    private int quantity;

    protected OrderItem() {}

    private OrderItem(Builder builder) {
        this.product = builder.product;
        this.quantity = builder.quantity;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public static class Builder {
        private Product product;
        private int quantity;

        public Builder product(Product product) {
            this.product = product;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public OrderItem build() {
            return new OrderItem(this);
        }
    }
}
