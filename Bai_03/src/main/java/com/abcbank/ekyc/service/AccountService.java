package com.abcbank.ekyc.service;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;

/**
 * Giao diện khai báo các nghiệp vụ xử lý tài khoản khách hàng.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
public interface AccountService {

    /**
     * Nghiệp vụ đăng ký mở tài khoản thanh toán ban đầu cho khách hàng qua eKYC.
     *
     * @param request đối tượng DTO chứa thông tin đăng ký của khách hàng.
     * @return đối tượng DTO phản hồi chứa ID, Số tài khoản và Trạng thái sau khi đăng ký thành công.
     * @throws com.abcbank.ekyc.exception.EkycException nếu xảy ra các lỗi trùng lặp dữ liệu hoặc vi phạm quy tắc nghiệp vụ.
     */
    AccountRegistrationResponse registerAccount(AccountRegistrationRequest request);
}
