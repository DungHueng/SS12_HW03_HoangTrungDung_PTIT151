package com.abcbank.ekyc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Lớp xử lý ngoại lệ tập trung cho toàn bộ ứng dụng (Global Exception Handler).
 * Tự động chặn các lỗi nghiệp vụ và lỗi xác thực dữ liệu đầu vào để trả về định dạng JSON chuẩn hóa.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý ngoại lệ xác thực dữ liệu đầu vào (Bean Validation - Jakarta Validation).
     * Trích xuất chi tiết tất cả các thuộc tính bị vi phạm và thông báo lỗi tương ứng.
     *
     * @param ex ngoại lệ chứa thông tin vi phạm validation.
     * @return ResponseEntity chứa cấu trúc ErrorResponse chuẩn với mã trạng thái HTTP 400 (Bad Request).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> details = new HashMap<>();
        
        // Duyệt qua toàn bộ danh sách các trường bị vi phạm validation để lấy thông điệp lỗi
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            details.put(fieldName, errorMessage);
        });

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message("Dữ liệu đầu vào không hợp lệ. Vui lòng kiểm tra lại các trường thông tin.")
                .details(details)
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Xử lý ngoại lệ nghiệp vụ tùy chỉnh thuộc hệ thống eKYC (EkycException).
     *
     * @param ex ngoại lệ nghiệp vụ được ném ra từ tầng Service.
     * @return ResponseEntity chứa thông điệp lỗi và HttpStatus tương ứng cấu hình trong ngoại lệ.
     */
    @ExceptionHandler(EkycException.class)
    public ResponseEntity<ErrorResponse> handleEkycException(EkycException ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(ex.getStatus().value())
                .error(ex.getStatus().getReasonPhrase())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(errorResponse, ex.getStatus());
    }

    /**
     * Xử lý tất cả các ngoại lệ hệ thống không được định nghĩa trước (Catch-all Exception handler).
     * Đảm bảo không để rò rỉ thông tin chi tiết về lỗi kỹ thuật (stack trace) ra ngoài Client.
     *
     * @param ex ngoại lệ hệ thống.
     * @return ResponseEntity chứa thông báo lỗi chung và mã trạng thái HTTP 500 (Internal Server Error).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex) {
        // Ghi log chi tiết lỗi hệ thống trên server (ở môi trường sản xuất thực tế)
        // System.err.println(ex.getMessage()); 
        
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message("Đã xảy ra sự cố kỹ thuật trên hệ thống. Vui lòng liên hệ quản trị viên.")
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
