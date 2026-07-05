package com.abcbank.ekyc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Lớp Entity ánh xạ bảng CSDL biểu diễn thông tin tài khoản ngân hàng của khách hàng.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Entity
@Table(name = "accounts", uniqueConstraints = {
    @UniqueConstraint(columnNames = "phone"),
    @UniqueConstraint(columnNames = "email"),
    @UniqueConstraint(columnNames = "citizen_id"),
    @UniqueConstraint(columnNames = "account_number")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    /**
     * Khóa chính của bảng tài khoản, sinh tự động dạng tăng dần.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Họ và tên đầy đủ của khách hàng đăng ký.
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Số điện thoại liên hệ cá nhân (Duy nhất trong hệ thống).
     */
    @Column(name = "phone", nullable = false, length = 15)
    private String phone;

    /**
     * Địa chỉ Email cá nhân (Duy nhất trong hệ thống).
     */
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    /**
     * Số Căn cước công dân - 12 chữ số (Duy nhất trong hệ thống).
     */
    @Column(name = "citizen_id", nullable = false, length = 12)
    private String citizenId;

    /**
     * Số tài khoản thanh toán được sinh tự động bởi hệ thống Core Banking (Duy nhất).
     */
    @Column(name = "account_number", nullable = false, length = 20)
    private String accountNumber;

    /**
     * Trạng thái hoạt động hiện tại của tài khoản.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccountStatus status;

    /**
     * Thời điểm đăng ký khởi tạo tài khoản trên hệ thống.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Tự động khởi tạo thời gian tạo tài khoản trước khi persist vào CSDL.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
