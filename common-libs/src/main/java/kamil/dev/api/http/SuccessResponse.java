// package kamil.dev.api.http;

// import com.fasterxml.jackson.annotation.JsonPropertyOrder;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;

// record ApiBody<T>(String status, T data) {
// public static <T> ApiBody<T> success(T data) {
// return new ApiBody<>("success", data);
// }
// }

// @JsonPropertyOrder({ "status", "data" })
// public class SuccessResponse<T> extends ResponseEntity<ApiBody<T>> {
// public SuccessResponse(T data) {
// this(data, HttpStatus.OK);
// }

// public SuccessResponse(T data, HttpStatus status) {
// super(ApiBody.success(data), status);
// }
// }
