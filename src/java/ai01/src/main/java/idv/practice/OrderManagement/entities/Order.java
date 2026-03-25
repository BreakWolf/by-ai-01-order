package idv.practice.OrderManagement.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 訂單實體
 */
public class Order {
    /**
     * 訂單 ID (GUID)
     */
    private UUID id;
    /**
     * 訂單金額
     */
    private BigDecimal amount;
    /**
     * 訂單狀態
     */
    private OrderStatus status;
    /**
     * 訂單建立時間
     */
    private LocalDateTime created_at;
    /**
     * 訂單更新時間
     */
    private LocalDateTime updated_at;

    public Order(UUID id, BigDecimal amount, OrderStatus status, LocalDateTime created_at, LocalDateTime updated_at) {
        this.id = id;
        this.amount = amount;
        this.status = status;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }
}
