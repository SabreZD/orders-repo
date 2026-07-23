package za.ac.cput.ordersystem.factory;

import za.ac.cput.ordersystem.domain.InStoreOrder;
import za.ac.cput.ordersystem.domain.OnlineOrder;
import za.ac.cput.ordersystem.util.Helper;

import java.util.Date;

public class OrderFactory {

    public static OnlineOrder createOnlineOrder(
            String deliveryAddress,
            String shippingCode
    ) {

        if (Helper.isNullOrEmpty(deliveryAddress) ||
                Helper.isNullOrEmpty(shippingCode)) {
            return null;
        }


        return new OnlineOrder.Builder()
                .orderId(Helper.generateId("ORD-"))
                .date(new Date())
                .status("CREATED")
                .deliveryAddress(deliveryAddress)
                .shippingCode(shippingCode)
                .build();
    }

    public static InStoreOrder createInStoreOrder(
            double immediatePayment,
            String cashierName
    ) {

        if (immediatePayment <= 0) {
            throw new IllegalArgumentException("Payment must be greater than zero");
        }

        if (Helper.isNullOrEmpty(cashierName)){
            return null;
        }

        return new InStoreOrder.Builder()
                .orderId(Helper.generateId("ORD-"))
                .date(new Date())
                .status("PAID")
                .immediatePayment(immediatePayment)
                .cashierName(cashierName)
                .build();
    }




}
