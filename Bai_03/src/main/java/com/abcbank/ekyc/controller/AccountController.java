package com.abcbank.ekyc.controller;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;
import com.abcbank.ekyc.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Lớp REST Controller cung cấp API phục vụ đăng ký mở tài khoản ngân hàng trực tuyến.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    /**
     * Hàm khởi tạo tiêm dependency cho AccountService.
     *
     * @param accountService service xử lý tài khoản.
     */
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * API thực hiện đăng ký tài khoản thanh toán ban đầu của khách hàng qua eKYC.
     * Tiếp nhận dữ liệu, thực hiện kiểm tra validation và gọi service nghiệp vụ.
     *
     * @param request dữ liệu thông tin đăng ký chứa trong thân request (JSON body).
     * @return ResponseEntity chứa kết quả đăng ký tài khoản và mã trạng thái HTTP 201 (Created).
     */
    @PostMapping("/register")
    public ResponseEntity<AccountRegistrationResponse> registerAccount(
            @Valid @RequestBody AccountRegistrationRequest request) {
        // Gọi service nghiệp vụ để xử lý đăng ký tài khoản
        AccountRegistrationResponse response = accountService.registerAccount(request);
        
        // Trả về dữ liệu kết quả kèm HttpStatus 201 Created
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
