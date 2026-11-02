package kamil.dev.paymentservice.domain;

import org.springframework.stereotype.Service;

import kamil.dev.api.http.payment.PaymentCreateDTO;
import kamil.dev.api.http.payment.PaymentStatus;
import kamil.dev.paymentservice.domain.db.PaymentEntity;
import kamil.dev.paymentservice.domain.db.PaymentEntityMapper;
import kamil.dev.paymentservice.domain.db.PaymentRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentService
 */
@Service
@Slf4j
@AllArgsConstructor
public class PaymentService {
    private final PaymentRepository repository;
    private final PaymentEntityMapper mapper;

    public PaymentEntity makePayment(PaymentCreateDTO paymentCreateDTO) {
        log.info("Create payment: {}", paymentCreateDTO);

        var found = this.repository.findByOrderId(paymentCreateDTO.orderId());

        if (found.isPresent()) {
            log.info("Payment already exists for orderId={}", paymentCreateDTO.orderId());
            return found.get();
        }

        var entity = this.mapper.toEntity(paymentCreateDTO);

        entity.setStatus(PaymentStatus.PENDING);

        return this.repository.save(entity);
    }

}
