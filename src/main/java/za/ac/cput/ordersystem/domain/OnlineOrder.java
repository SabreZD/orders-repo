package za.ac.cput.ordersystem.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Date;

@Entity
@DiscriminatorValue("online")
public class OnlineOrder extends Order {

    private String deliveryAddress;
    private String shippingCode;

    protected OnlineOrder() {}

    private OnlineOrder(Builder builder) {
        super(builder);
        this.deliveryAddress = builder.deliveryAddress;
        this.shippingCode = builder.shippingCode;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getShippingCode() {
        return shippingCode;
    }

    public static class Builder extends Order.Builder {

        private String deliveryAddress;
        private String shippingCode;

        @Override
        public Builder orderId(String orderId) {
            super.orderId(orderId);
            return this;
        }

        @Override
        public Builder date(Date date) {
            super.date(date);
            return this;
        }

        @Override
        public Builder status(String status) {
            super.status(status);
            return this;
        }

        public Builder deliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
            return this;
        }

        public Builder shippingCode(String shippingCode) {
            this.shippingCode = shippingCode;
            return this;
        }

        @Override
        public OnlineOrder build() {
            return new OnlineOrder(this);
        }
    }
}
