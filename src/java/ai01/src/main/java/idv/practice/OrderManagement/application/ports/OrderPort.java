package idv.practice.OrderManagement.application.ports;

import idv.practice.OrderManagement.entities.Order;

import java.util.Optional;
import java.util.UUID;

/**
 * 訂單資料介面 (Port)
 */
public interface OrderPort {
    /**
     * 根據 ID 查詢訂單
     * @param id 訂單 ID
     * @return 訂單 (Optional)
     */
    Optional<Order> findById(UUID id);

    /**
     * 儲存訂單
     * @param order 訂單實體
     */
    void saveOrder(Order order);
}
