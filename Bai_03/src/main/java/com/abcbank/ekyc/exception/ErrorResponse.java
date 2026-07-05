package com.abcbank.ekyc.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Định dạng chuẩn cho cấu trúc phản hồi lỗi của các API trong hệ thống.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@AllArgsConstructor
@Builder
public class ErrorResponse {

    /**
     * Thời điểm xảy ra lỗi.
     */
    private LocalDateTime timestamp;

    /**
     * Mã số trạng thái HTTP (HTTP Status Code).
     */
    private int status;

    /**
     * Tên của lỗi HTTP tương ứng (ví dụ: Bad Request, Conflict).
     */
    private String error;

    /**
     * Thông báo lỗi chi tiết dành cho người dùng cuối.
     */
    private String message;

    /**
     * Danh sách các chi tiết lỗi kiểm dữ liệu đầu vào (nếu có).
     * Khóa là tên thuộc tính lỗi (ví dụ: "phone", "email"), giá trị là thông báo lỗi cụ thể.
     */
    private Map<String, String> details;
}
