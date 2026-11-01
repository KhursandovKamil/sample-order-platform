package kamil.dev.api.http.order;

import java.util.Set;

import jakarta.validation.constraints.NotNull;

/**
 * OrderCreateDTO
 */
public record OrderCreateDTO(
        @NotNull Long customerId,
        @NotNull String address,
        Set<OrderCreateItemDTO> orderItems) {
}
