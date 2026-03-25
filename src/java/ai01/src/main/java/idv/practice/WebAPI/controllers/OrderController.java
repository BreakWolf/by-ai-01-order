package idv.practice.WebAPI.controllers;

import idv.practice.Common.Failure;
import idv.practice.Common.Result;
import idv.practice.Common.Success;
import idv.practice.OrderManagement.application.services.OrderService;
import idv.practice.OrderManagement.entities.Order;
import idv.practice.WebAPI.dto.ApiResponse;
import idv.practice.WebAPI.dto.CreateOrderRequest;
import idv.practice.WebAPI.dto.OrderResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.UUID;

@Validated
@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order API", description = "訂單管理 RESTful API")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "建立訂單")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        Result<Order> result = orderService.createOrder(request.getAmount());
        return mapResult(result, HttpStatus.CREATED);
    }

    @PostMapping("/{orderId}/pay")
    @Operation(summary = "支付訂單")
    public ResponseEntity<ApiResponse<OrderResponse>> payOrder(@PathVariable UUID orderId) {
        Result<Order> result = orderService.payOrder(orderId);
        return mapResult(result, HttpStatus.OK);
    }

    @PostMapping("/{orderId}/cancel")
    @Operation(summary = "取消訂單")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(@PathVariable UUID orderId) {
        Result<Order> result = orderService.cancelOrder(orderId);
        return mapResult(result, HttpStatus.OK);
    }

    private ResponseEntity<ApiResponse<OrderResponse>> mapResult(Result<Order> result, HttpStatus successStatus) {
        if (result instanceof Success) {
            Order order = ((Success<Order>) result).getData();
            return ResponseEntity.status(successStatus).body(ApiResponse.success(OrderResponse.from(order)));
        }

        if (result instanceof Failure) {
            String message = ((Failure<Order>) result).getMessage();
            return ResponseEntity.badRequest().body(ApiResponse.failure(message));
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.failure("未知結果型別"));
    }
}
