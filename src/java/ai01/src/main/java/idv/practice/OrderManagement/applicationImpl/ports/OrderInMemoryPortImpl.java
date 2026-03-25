package idv.practice.OrderManagement.applicationImpl.ports;

import idv.practice.OrderManagement.application.ports.OrderPort;
import idv.practice.OrderManagement.entities.Order;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 訂單資料 Port 的記憶體實作
 */
public class OrderInMemoryPortImpl implements OrderPort {

    private final Map<UUID, Order> store = new ConcurrentHashMap<>();

    @Override
    public Optional<Order> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void saveOrder(Order order) {
        store.put(order.getId(), order);
    }
}
