package kamil.dev.api.http;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    private ErrorResponse buildErrorResponse(String message) {
        return new ErrorResponse(
                message,
                LocalDateTime.now());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception e) {
        log.error("Generic error", e);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(this.buildErrorResponse("Internal server error"));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFoundException(EntityNotFoundException e) {
        log.error("Entity not found error", e);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(this.buildErrorResponse("Entity not found error"));
    }

    @ExceptionHandler(exception = {
            IllegalArgumentException.class,
            IllegalStateException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(RuntimeException e) {
        log.error("Bad request error", e);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(this.buildErrorResponse("Bad request error"));
    }
}
