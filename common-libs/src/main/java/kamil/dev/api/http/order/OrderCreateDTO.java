package kamil.dev.api.http.order;

import java.util.Set;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

/**
 * OrderCreateDTO
 */
public record OrderCreateDTO(
        @NotNull Long customerId,
        @NotNull @NotEmpty String address,
        @NotNull @NotEmpty Set<OrderCreateItemDTO> orderItems) {
}
