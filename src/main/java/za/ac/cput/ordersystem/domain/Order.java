package za.ac.cput.ordersystem.domain;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "order_type")
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(
                value = InStoreOrder.class,
                name = "instore"
        ),
        @JsonSubTypes.Type(
                value = OnlineOrder.class,
                name = "online"
        )
})
public abstract class Order {

    @Id
    private String orderId;

    private Date date;

    private String status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL
    )
    private List<OrderItem> items = new ArrayList<>();

    public String getOrderId() {
        return orderId;
    }

    public Date getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    protected Order() {
    }

    protected Order(Builder builder) {
        this.orderId = builder.orderId;
        this.date = builder.date;
        this.status = builder.status;
    }

    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public static abstract class Builder {

        private String orderId;
        private Date date;
        private String status;

        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder date(Date date) {
            this.date = date;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public abstract Order build();
    }
}

