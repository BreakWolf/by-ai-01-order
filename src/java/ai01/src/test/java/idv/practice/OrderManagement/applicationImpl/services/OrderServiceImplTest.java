package idv.practice.OrderManagement.applicationImpl.services;

import idv.practice.Common.Failure;
import idv.practice.Common.Result;
import idv.practice.Common.Success;
import idv.practice.OrderManagement.application.ports.OrderPort;
import idv.practice.OrderManagement.entities.Order;
import idv.practice.OrderManagement.entities.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceImplTest {

    @Mock
    private OrderPort orderPort;

    @InjectMocks
    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createOrder_success() {
        BigDecimal amount = BigDecimal.valueOf(100.00);

        Result<Order> result = orderService.createOrder(amount);

        assertTrue(result instanceof Success);
        Order createdOrder = ((Success<Order>) result).getData();
        assertNotNull(createdOrder.getId());
        assertEquals(amount, createdOrder.getAmount());
        assertEquals(OrderStatus.CREATED, createdOrder.getStatus());
        assertNotNull(createdOrder.getCreated_at());
        assertNotNull(createdOrder.getUpdated_at());
        verify(orderPort, times(1)).saveOrder(any(Order.class));
    }

    @Test
    void createOrder_invalidAmount() {
        BigDecimal amount = BigDecimal.valueOf(-10.00);

        Result<Order> result = orderService.createOrder(amount);

        assertTrue(result instanceof Failure);
        assertEquals("OrderService 驗證錯誤: 訂單金額不能為空或小於等於零", ((Failure<Order>) result).getMessage());
        verify(orderPort, never()).saveOrder(any(Order.class));
    }

    @Test
    void payOrder_success() {
        UUID orderId = UUID.randomUUID();
        Order order = new Order(orderId, BigDecimal.valueOf(100.00), OrderStatus.CREATED, LocalDateTime.now(), LocalDateTime.now());

        when(orderPort.findById(orderId)).thenReturn(Optional.of(order));

        Result<Order> result = orderService.payOrder(orderId);

        assertTrue(result instanceof Success);
        Order paidOrder = ((Success<Order>) result).getData();
        assertEquals(OrderStatus.PAID, paidOrder.getStatus());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, times(1)).saveOrder(order);
    }

    @Test
    void payOrder_orderNotFound() {
        UUID orderId = UUID.randomUUID();

        when(orderPort.findById(orderId)).thenReturn(Optional.empty());

        Result<Order> result = orderService.payOrder(orderId);

        assertTrue(result instanceof Failure);
        assertEquals("OrderService 驗證錯誤: 訂單不存在", ((Failure<Order>) result).getMessage());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, never()).saveOrder(any(Order.class));
    }

    @Test
    void payOrder_invalidStatus() {
        UUID orderId = UUID.randomUUID();
        Order order = new Order(orderId, BigDecimal.valueOf(100.00), OrderStatus.PAID, LocalDateTime.now(), LocalDateTime.now());

        when(orderPort.findById(orderId)).thenReturn(Optional.of(order));

        Result<Order> result = orderService.payOrder(orderId);

        assertTrue(result instanceof Failure);
        assertEquals("OrderService 驗證錯誤: 訂單狀態必須是 CREATED 才能支付", ((Failure<Order>) result).getMessage());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, never()).saveOrder(any(Order.class));
    }

    @Test
    void cancelOrder_success() {
        UUID orderId = UUID.randomUUID();
        Order order = new Order(orderId, BigDecimal.valueOf(100.00), OrderStatus.CREATED, LocalDateTime.now(), LocalDateTime.now());

        when(orderPort.findById(orderId)).thenReturn(Optional.of(order));

        Result<Order> result = orderService.cancelOrder(orderId);

        assertTrue(result instanceof Success);
        Order cancelledOrder = ((Success<Order>) result).getData();
        assertEquals(OrderStatus.CANCELLED, cancelledOrder.getStatus());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, times(1)).saveOrder(order);
    }

    @Test
    void cancelOrder_orderNotFound() {
        UUID orderId = UUID.randomUUID();

        when(orderPort.findById(orderId)).thenReturn(Optional.empty());

        Result<Order> result = orderService.cancelOrder(orderId);

        assertTrue(result instanceof Failure);
        assertEquals("OrderService 驗證錯誤: 訂單不存在", ((Failure<Order>) result).getMessage());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, never()).saveOrder(any(Order.class));
    }

    @Test
    void cancelOrder_invalidStatus() {
        UUID orderId = UUID.randomUUID();
        Order order = new Order(orderId, BigDecimal.valueOf(100.00), OrderStatus.PAID, LocalDateTime.now(), LocalDateTime.now());

        when(orderPort.findById(orderId)).thenReturn(Optional.of(order));

        Result<Order> result = orderService.cancelOrder(orderId);

        assertTrue(result instanceof Failure);
        assertEquals("OrderService 驗證錯誤: 訂單狀態必須是 CREATED 才能取消", ((Failure<Order>) result).getMessage());
        verify(orderPort, times(1)).findById(orderId);
        verify(orderPort, never()).saveOrder(any(Order.class));
    }
}
