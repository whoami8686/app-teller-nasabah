package backend.app_teller_nasabah.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import backend.app_teller_nasabah.model.ErrorDetail;
import backend.app_teller_nasabah.model.WebResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	private static final String STATUS = "status";
	private static final String ERROR = "error";

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<WebResponse<Object>> handleResponseStatusException(
	        ResponseStatusException ex) {

	    List<ErrorDetail> errorDetails = new ArrayList<>();

	    ErrorDetail errorDetail = ErrorDetail.builder()
	            .field(null)
	            .message(ex.getReason())
	            .errorCode(String.valueOf(ex.getStatusCode().value()))
	            .build();

	    errorDetails.add(errorDetail);

	    WebResponse<Object> response = WebResponse.builder()
	            .data(null)
	            .errors(errorDetails)
	            .build();

	    return ResponseEntity
	            .status(ex.getStatusCode())
	            .body(response);
	}
	
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<WebResponse<Object>> handleConstraintViolation(
            ConstraintViolationException ex) {

    	String message = "Validation Error";
    	List<ErrorDetail> errorDetails = new ArrayList<>();
    	
		for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
			message = violation.getMessage();
			break;
		}

		for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {

	        ErrorDetail errorDetail = ErrorDetail.builder()
	                .field(violation.getPropertyPath().toString())
	                .message(violation.getMessage())
	                .errorCode(String.valueOf(HttpStatus.BAD_REQUEST.value()))
	                .build();

	        errorDetails.add(errorDetail);
	    }
		
		WebResponse<Object> response = WebResponse.builder()
			.data(null)
			.errors(errorDetails)
			.build();

		
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }
}
