package com.warehouse;

import com.warehouse.entity.Order;
import com.warehouse.entity.Customer;
import com.warehouse.repository.OrderRepository;
import com.warehouse.repository.CustomerRepository;
import com.warehouse.service.OrderService;
import com.warehouse.dto.CreateOrderRequest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    @Test
    public void testCreateOrderWithValidCustomer() {
        OrderRepository orderRepo = Mockito.mock(OrderRepository.class);
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        OrderService service = new OrderService();
        // Inject mocks
        service.setOrderRepository(orderRepo);
        service.setCustomerRepository(customerRepo);
        Customer customer = new Customer(); customer.setId(1L);
        Mockito.when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));
        CreateOrderRequest request = new CreateOrderRequest();
        request.setOrderDate(java.time.LocalDate.of(2026, 4, 19));
        request.setPriorityLevel(5);
        Order savedOrder = new Order();
        savedOrder.setOrderDate(request.getOrderDate());
        savedOrder.setPriorityLevel(request.getPriorityLevel());
        savedOrder.setCustomer(customer);
        Mockito.when(orderRepo.save(Mockito.any(Order.class))).thenReturn(savedOrder);
        Order result = service.createOrder(request, 1L);
        assertNotNull(result);
        assertEquals(customer, result.getCustomer());
        assertEquals(request.getOrderDate(), result.getOrderDate());
        assertEquals(request.getPriorityLevel(), result.getPriorityLevel());
    }
}
