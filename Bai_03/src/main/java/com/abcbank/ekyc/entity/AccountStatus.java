package com.abcbank.ekyc.entity;

/**
 * Định nghĩa các trạng thái của tài khoản đăng ký mở qua hệ thống eKYC.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
public enum AccountStatus {
    /**
     * Tài khoản ở trạng thái chờ xác thực thêm hoặc chờ hậu kiểm.
     */
    PENDING,

    /**
     * Tài khoản ở trạng thái hoạt động chính thức và sẵn sàng sử dụng.
     */
    ACTIVE
}
