package kamil.dev.paymentservice.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kamil.dev.api.http.SuccessResponse;
import kamil.dev.api.http.payment.PaymentCreateDTO;
import kamil.dev.api.http.payment.PaymentDTO;
import kamil.dev.paymentservice.domain.PaymentService;
import kamil.dev.paymentservice.domain.db.PaymentEntityMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentController
 */

@Slf4j
@AllArgsConstructor
@RequestMapping("/api/payments")
@RestController
public class PaymentController {
    private final PaymentService service;
    private final PaymentEntityMapper mapper;

    @PostMapping
    public SuccessResponse<PaymentDTO> makePayment(
            @RequestBody @Valid PaymentCreateDTO paymentCreateDTO) {
        log.info("Create payment: {}", paymentCreateDTO);

        var entity = this.service.makePayment(paymentCreateDTO);
        var payment = this.mapper.toPaymentDTO(entity);

        return new SuccessResponse<PaymentDTO>(payment);
    }
}
