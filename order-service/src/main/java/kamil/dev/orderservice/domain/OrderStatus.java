package kamil.dev.orderservice.domain;

/**
 * OrderStatus
 */
public enum OrderStatus {
    PENDING_PAYMENT,
    PAID,
    PAYMENT_FAILED,
    PENDING_DELIVERY,
    DELIVERED,
}
