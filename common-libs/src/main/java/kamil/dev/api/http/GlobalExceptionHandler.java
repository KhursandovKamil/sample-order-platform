
// @ControllerAdvice
// public class GlobalExceptionHandler {
// private static final Logger log =
// LoggerFactory.getLogger(GlobalExceptionHandler.class);

// private ErrorResponse buildErrorResponse(String message) {
// return new ErrorResponse(
// message,
// LocalDateTime.now());
// }

// @ExceptionHandler(Exception.class)
// public ResponseEntity<ErrorResponse> handleGenericException(Exception e) {
// log.error("Generic error", e);

// return ResponseEntity
// .status(HttpStatus.INTERNAL_SERVER_ERROR)
// .body(this.buildErrorResponse("Internal server error"));
// }

// @ExceptionHandler(EntityNotFoundException.class)
// public ResponseEntity<ErrorResponse>
// handleEntityNotFoundException(EntityNotFoundException e) {
// log.error("Entity not found error", e);

// return ResponseEntity
// .status(HttpStatus.NOT_FOUND)
// .body(this.buildErrorResponse("Entity not found error"));
// }

// @ExceptionHandler(exception = {
// IllegalArgumentException.class,
// IllegalStateException.class,
// MethodArgumentNotValidException.class
// })
// public ResponseEntity<ErrorResponse>
// handleIllegalArgumentException(RuntimeException e) {
// log.error("Bad request error", e);

// return ResponseEntity
// .status(HttpStatus.BAD_REQUEST)
// .body(this.buildErrorResponse("Bad request error"));
// }
// }
