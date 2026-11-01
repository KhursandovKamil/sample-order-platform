package kamil.dev.api.http.order;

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
