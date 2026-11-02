package kamil.dev.orderservice.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kamil.dev.api.http.SuccessResponse;
import kamil.dev.api.http.order.OrderCreateDTO;
import kamil.dev.api.http.order.OrderDTO;
import kamil.dev.orderservice.domain.db.OrderEntity;
import kamil.dev.orderservice.domain.db.OrderEntityMapper;
import kamil.dev.orderservice.domain.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * OrderController
 */
@Slf4j
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;
    private final OrderEntityMapper mapper;

    @PostMapping
    public SuccessResponse<OrderDTO> create(
            @RequestBody @Valid OrderCreateDTO payload) {
        log.info("create order: {}", payload);

        OrderEntity orderEntity = this.service.create(payload);

        OrderDTO order = this.mapper.toOrderDTO(orderEntity);

        return new SuccessResponse<>(order);
    }

    @GetMapping("/{id}")
    public SuccessResponse<OrderDTO> readById(
            @PathVariable("id") Long id) {
        log.info("readById: id={}", id);

        OrderEntity orderEntity = this.service.getById(id);

        OrderDTO order = this.mapper.toOrderDTO(orderEntity);

        return new SuccessResponse<>(order);
    }

    @PostMapping("/{id}/pay")
    public SuccessResponse<Boolean> pay(
            @PathVariable("id") Long id) {
        log.info("TODO: pay the order, id={}", id);

        return new SuccessResponse<>(true);
    }
}
