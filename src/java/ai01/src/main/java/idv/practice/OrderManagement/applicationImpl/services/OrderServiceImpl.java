package idv.practice.OrderManagement.applicationImpl.services;

import idv.practice.Common.Failure;
import idv.practice.Common.Result;
import idv.practice.Common.Success;
import idv.practice.OrderManagement.application.ports.OrderPort;
import idv.practice.OrderManagement.application.services.OrderService;
import idv.practice.OrderManagement.entities.Order;
import idv.practice.OrderManagement.entities.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * 訂單服務實作
 */
public class OrderServiceImpl implements OrderService {

    private final OrderPort orderPort;

    public OrderServiceImpl(OrderPort orderPort) {
        this.orderPort = orderPort;
    }

    @Override
    public Result<Order> createOrder(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new Failure<>("OrderService 驗證錯誤: 訂單金額不能為空或小於等於零");
        }

        try {
            Order order = new Order(UUID.randomUUID(), amount, OrderStatus.CREATED, LocalDateTime.now(), LocalDateTime.now());
            orderPort.saveOrder(order);
            return new Success<>(order);
        } catch (Exception e) {
            return new Failure<>("OrderService 介接 OrderPort 錯誤: " + e.getMessage());
        }
    }

    @Override
    public Result<Order> payOrder(UUID orderId) {
        if (orderId == null) {
            return new Failure<>("OrderService 驗證錯誤: 訂單 ID 不能為空");
        }

        try {
            Optional<Order> orderOptional = orderPort.findById(orderId);
            if (!orderOptional.isPresent()) {
                return new Failure<>("OrderService 驗證錯誤: 訂單不存在");
            }
            Order order = orderOptional.get();
            if (order.getStatus() != OrderStatus.CREATED) {
                return new Failure<>("OrderService 驗證錯誤: 訂單狀態必須是 CREATED 才能支付");
            }
            order.setStatus(OrderStatus.PAID);
            order.setUpdated_at(LocalDateTime.now());
            orderPort.saveOrder(order);
            return new Success<>(order);
        } catch (Exception e) {
            return new Failure<>("OrderService 介接 OrderPort 錯誤: " + e.getMessage());
        }
    }

    @Override
    public Result<Order> cancelOrder(UUID orderId) {
        if (orderId == null) {
            return new Failure<>("OrderService 驗證錯誤: 訂單 ID 不能為空");
        }

        try {
            Optional<Order> orderOptional = orderPort.findById(orderId);
            if (!orderOptional.isPresent()) {
                return new Failure<>("OrderService 驗證錯誤: 訂單不存在");
            }
            Order order = orderOptional.get();
            if (order.getStatus() != OrderStatus.CREATED) {
                return new Failure<>("OrderService 驗證錯誤: 訂單狀態必須是 CREATED 才能取消");
            }
            order.setStatus(OrderStatus.CANCELLED);
            order.setUpdated_at(LocalDateTime.now());
            orderPort.saveOrder(order);
            return new Success<>(order);
        } catch (Exception e) {
            return new Failure<>("OrderService 介接 OrderPort 錯誤: " + e.getMessage());
        }
    }
}
