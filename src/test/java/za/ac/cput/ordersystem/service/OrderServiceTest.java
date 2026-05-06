package za.ac.cput.ordersystem.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import za.ac.cput.ordersystem.domain.InStoreOrder;
import za.ac.cput.ordersystem.domain.OnlineOrder;
import za.ac.cput.ordersystem.domain.Order;
import za.ac.cput.ordersystem.domain.OrderRequestDTO;
import za.ac.cput.ordersystem.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

        @Mock
        private OrderRepository repository;

        @InjectMocks
        private OrderService service;

        @Test
        void testReadOnlineOrder() {

            OnlineOrder order = new OnlineOrder.Builder()
                    .orderId("1")
                    .date(null)
                    .status("CREATED")
                    .deliveryAddress("Cape Town")
                    .shippingCode("SHIP-123")
                    .build();

            when(repository.findById("1")).thenReturn(Optional.of(order));

            OnlineOrder result = (OnlineOrder) service.read("1");

            assertNotNull(result);
            assertEquals("1", result.getOrderId());
            assertEquals("Cape Town", result.getDeliveryAddress());
        }


        @Test
        void testCreateInStoreOrder() {
            OrderRequestDTO request = new OrderRequestDTO();
            request.type = "instore";
            request.immediatePayment = 200.0;
            request.cashierName = "John";

            when(repository.save(any(InStoreOrder.class)))
                    .thenAnswer(invocation -> invocation.getArgument(0));

            Order result = service.create(request);

            assertNotNull(result);
            assertTrue(result instanceof InStoreOrder);

            InStoreOrder inStore = (InStoreOrder) result;

            assertEquals(200.0, inStore.getImmediatePayment());
            assertEquals("John", inStore.getCashierName());
            assertNotNull(inStore.getOrderId());
            assertEquals("PAID", inStore.getStatus());
            verify(repository).save(any(InStoreOrder.class));
        }

        @Test
        void testGetAllOrders() {

            OnlineOrder online = new OnlineOrder.Builder()
                    .orderId("1")
                    .status("CREATED")
                    .deliveryAddress("Cape Town")
                    .shippingCode("S1")
                    .build();

            InStoreOrder store = new InStoreOrder.Builder()
                    .orderId("2")
                    .status("PAID")
                    .immediatePayment(100)
                    .cashierName("Jane")
                    .build();

            List<za.ac.cput.ordersystem.domain.Order> orders = List.of(online, store);

            when(repository.findAll()).thenReturn(orders);

            List<za.ac.cput.ordersystem.domain.Order> result = service.getAll();

            assertEquals(2, result.size());
            assertTrue(result.get(0) instanceof OnlineOrder || result.get(0) instanceof InStoreOrder);
        }
    }
