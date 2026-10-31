package kamil.dev.paymentservice.domain;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentService
 */
@Service
@Slf4j
@AllArgsConstructor
public class PaymentService {

    public void payOrderById(Long id) {
        throw new RuntimeException("Payment failed: " + id);
    }

}
