package idv.practice.OrderManagement.application.services;

import idv.practice.Common.Result;
import idv.practice.OrderManagement.entities.Order;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * 訂單服務介面
 */
public interface OrderService {
    /**
     * 建立訂單
     * @param amount 訂單金額
     * @return 訂單建立結果
     */
    Result<Order> createOrder(BigDecimal amount);

    /**
     * 支付訂單
     * @param orderId 訂單 ID
     * @return 訂單支付結果
     */
    Result<Order> payOrder(UUID orderId);

    /**
     * 取消訂單
     * @param orderId 訂單 ID
     * @return 訂單取消結果
     */
    Result<Order> cancelOrder(UUID orderId);
}
