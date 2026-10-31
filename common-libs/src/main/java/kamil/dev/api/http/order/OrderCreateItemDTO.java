package kamil.dev.api.http.order;

import jakarta.validation.constraints.NotNull;

/**
 * OrderCreateItemDTO
 */
public record OrderCreateItemDTO(
        @NotNull Long productId,
        @NotNull Long quantity) {
}
