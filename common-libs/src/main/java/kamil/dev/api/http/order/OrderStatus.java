package kamil.dev.api.http.order;

/**
 * OrderStatus
 */
public enum OrderStatus {
    PENDING_PAYMENT,
    PAYMENT_PAID,
    PAYMENT_FAILED,
    PENDING_DELIVERY,
    DELIVERY_ASSIGNED,
    DELIVERED,
}
