package com.abcbank.ekyc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

/**
 * Lớp DTO (Data Transfer Object) tiếp nhận thông tin yêu cầu đăng ký mở tài khoản mới của khách hàng.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegistrationRequest {

    /**
     * Họ và tên đầy đủ của khách hàng.
     * Bắt buộc nhập, không được để trống hoặc chỉ chứa khoảng trắng.
     */
    @NotBlank(message = "Họ và tên không được để trống")
    private String fullName;

    /**
     * Số điện thoại liên hệ cá nhân.
     * Định dạng theo số điện thoại Việt Nam (10 chữ số bắt đầu bằng 0, hoặc có mã quốc gia +84).
     */
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(0|\\+84)[3|5|7|8|9]\\d{8}$", 
             message = "Số điện thoại không hợp lệ. Vui lòng nhập định dạng Việt Nam (ví dụ: 0987654321 hoặc +84987654321)")
    private String phone;

    /**
     * Địa chỉ Email cá nhân của khách hàng.
     * Phải tuân thủ đúng định dạng email tiêu chuẩn.
     */
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Địa chỉ email không đúng định dạng (ví dụ: nguyenvan@gmail.com)")
    private String email;

    /**
     * Số Căn cước công dân (CCCD).
     * Yêu cầu chính xác 12 chữ số theo quy chuẩn định danh Việt Nam.
     */
    @NotBlank(message = "Số CCCD không được để trống")
    @Pattern(regexp = "^\\d{12}$", 
             message = "Số CCCD không hợp lệ. Số CCCD mới phải bao gồm chính xác 12 chữ số")
    private String citizenId;
}
