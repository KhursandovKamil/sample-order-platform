// package kamil.dev.orderservice.api;

// import org.springframework.stereotype.Component;

// import lombok.extern.slf4j.Slf4j;

// /**
// * PaymentClient
// */
// @Component
// @Slf4j
// public class PaymentClient {
// private final RestClient restClient;

// public PaymentClient(@Value("${payment-service.url}") String baseUrl) {
// this.restClient = RestClient.create(baseUrl);
// }

// public PaymentResponse pay(Long orderId) {
// return restClient.post()
// .uri("/api/payments")
// .body(new PaymentRequest(orderId))
// .retrieve()
// .body(PaymentResponse.class);
// }
// }
