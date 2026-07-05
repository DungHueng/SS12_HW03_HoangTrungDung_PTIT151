package com.abcbank.ekyc.exception;

import org.springframework.http.HttpStatus;
import lombok.Getter;

/**
 * Ngoại lệ tùy chỉnh cho các lỗi nghiệp vụ thuộc hệ thống định danh điện tử eKYC.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
public class EkycException extends RuntimeException {

    /**
     * Mã trạng thái HTTP mong muốn trả về cho Client.
     */
    private final HttpStatus status;

    /**
     * Hàm khởi tạo ngoại lệ eKYC với thông báo lỗi và mã trạng thái HTTP mặc định là BAD_REQUEST.
     *
     * @param message thông báo chi tiết lỗi nghiệp vụ.
     */
    public EkycException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    /**
     * Hàm khởi tạo ngoại lệ eKYC với thông báo lỗi và mã trạng thái HTTP tùy chọn.
     *
     * @param message thông báo chi tiết lỗi nghiệp vụ.
     * @param status mã trạng thái HTTP tương ứng.
     */
    public EkycException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
