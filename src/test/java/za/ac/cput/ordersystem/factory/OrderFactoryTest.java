package za.ac.cput.ordersystem.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.ordersystem.domain.InStoreOrder;
import za.ac.cput.ordersystem.domain.OnlineOrder;

import static org.junit.jupiter.api.Assertions.*;

public class OrderFactoryTest {

    @Test
    void testCreateOnlineOrder_Success() {

        OnlineOrder order = OrderFactory.createOnlineOrder(
                "Cape Town, South Africa",
                "SHIP-123"
        );

        assertNotNull(order);
        assertTrue(order instanceof OnlineOrder);

        assertEquals("Cape Town, South Africa", order.getDeliveryAddress());
        assertEquals("SHIP-123", order.getShippingCode());

        assertNotNull(order.getOrderId());
        assertEquals("CREATED", order.getStatus());
        assertNotNull(order.getDate());
    }

    @Test
    void testCreateOnlineOrder_InvalidInput_ReturnsNull() {

        OnlineOrder order = OrderFactory.createOnlineOrder(
                null,
                "SHIP-123"
        );

        assertNull(order);
    }

    @Test
    void testCreateOnlineOrder_InvalidShippingCode_ReturnsNull() {

        OnlineOrder order = OrderFactory.createOnlineOrder(
                "Cape Town",
                ""
        );

        assertNull(order);
    }

    @Test
    void testCreateInStoreOrder_Success() {

        InStoreOrder order = OrderFactory.createInStoreOrder(
                250.0,
                "John Cashier"
        );

        assertNotNull(order);
        assertTrue(order instanceof InStoreOrder);

        assertEquals(250.0, order.getImmediatePayment());
        assertEquals("John Cashier", order.getCashierName());

        assertNotNull(order.getOrderId());
        assertEquals("PAID", order.getStatus());
        assertNotNull(order.getDate());
    }

    @Test
    void testCreateInStoreOrder_InvalidPayment_ThrowsException() {

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                OrderFactory.createInStoreOrder(
                        0,
                        "John Cashier"
                )
        );

        assertEquals("Payment must be greater than zero", exception.getMessage());
    }

    @Test
    void testCreateInStoreOrder_InvalidCashier_ReturnsNull() {

        InStoreOrder order = OrderFactory.createInStoreOrder(
                100,
                ""
        );

        assertNull(order);
    }
}