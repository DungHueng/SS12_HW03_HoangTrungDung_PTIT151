package com.abcbank.ekyc.dto;

import com.abcbank.ekyc.entity.AccountStatus;
import lombok.*;

/**
 * Lớp DTO phản hồi kết quả đăng ký mở tài khoản thành công về phía người dùng.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegistrationResponse {

    /**
     * Mã định danh duy nhất của bản ghi tài khoản vừa được tạo trong hệ thống CSDL.
     */
    private Long accountId;

    /**
     * Số tài khoản thanh toán chính thức được hệ thống sinh tự động.
     */
    private String accountNumber;

    /**
     * Trạng thái đăng ký tài khoản (PENDING - Chờ kích hoạt / ACTIVE - Hoạt động ngay).
     */
    private AccountStatus status;
}
