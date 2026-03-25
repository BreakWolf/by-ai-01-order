package idv.practice.WebAPI.config;

import idv.practice.OrderManagement.application.ports.OrderPort;
import idv.practice.OrderManagement.application.services.OrderService;
import idv.practice.OrderManagement.applicationImpl.ports.OrderInMemoryPortImpl;
import idv.practice.OrderManagement.applicationImpl.services.OrderServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DIConfig {

    @Bean
    public OrderPort orderPort() {
        return new OrderInMemoryPortImpl();
    }

    @Bean
    public OrderService orderService(OrderPort orderPort) {
        return new OrderServiceImpl(orderPort);
    }
}
