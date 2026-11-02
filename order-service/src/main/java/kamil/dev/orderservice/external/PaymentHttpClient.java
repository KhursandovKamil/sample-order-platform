package kamil.dev.orderservice.external;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import kamil.dev.api.http.payment.PaymentCreateDTO;
import kamil.dev.api.http.payment.PaymentDTO;

/**
 * PaymentHttpClient
 */
@HttpExchange(accept = "application/json", contentType = "application/json", url = "/api/payments")
public interface PaymentHttpClient {

    @PostExchange
    PaymentDTO createPayment(@RequestBody PaymentCreateDTO paymentCreateDTO);

}
