package za.ac.cput.ordersystem.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Date;

@Entity
@DiscriminatorValue("instore")
public class InStoreOrder extends Order {

    private double immediatePayment;
    private String cashierName;

    protected InStoreOrder() {}

    private InStoreOrder(Builder builder) {
        super(builder);
        this.immediatePayment = builder.immediatePayment;
        this.cashierName = builder.cashierName;
    }

    public double getImmediatePayment() {
        return immediatePayment;
    }

    public String getCashierName() {
        return cashierName;
    }

    public static class Builder extends Order.Builder {

        private double immediatePayment;
        private String cashierName;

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

        public Builder immediatePayment(double immediatePayment) {
            this.immediatePayment = immediatePayment;
            return this;
        }

        public Builder cashierName(String cashierName) {
            this.cashierName = cashierName;
            return this;
        }

        @Override
        public InStoreOrder build() {
            return new InStoreOrder(this);
        }
    }
}
