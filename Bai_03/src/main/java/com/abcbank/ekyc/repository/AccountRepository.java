package com.abcbank.ekyc.repository;

import com.abcbank.ekyc.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Giao tiếp lớp Repository quản lý các truy vấn và tương tác CSDL cho thực thể Account.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    /**
     * Tìm kiếm tài khoản theo số tài khoản thanh toán.
     *
     * @param accountNumber số tài khoản cần tìm.
     * @return một Optional chứa thông tin tài khoản nếu tìm thấy.
     */
    Optional<Account> findByAccountNumber(String accountNumber);

    /**
     * Kiểm tra sự tồn tại của số điện thoại đăng ký trong hệ thống.
     *
     * @param phone số điện thoại cần kiểm tra.
     * @return true nếu đã tồn tại, ngược lại trả về false.
     */
    boolean existsByPhone(String phone);

    /**
     * Kiểm tra sự tồn tại của địa chỉ Email đăng ký trong hệ thống.
     *
     * @param email địa chỉ email cần kiểm tra.
     * @return true nếu đã tồn tại, ngược lại trả về false.
     */
    boolean existsByEmail(String email);

    /**
     * Kiểm tra sự tồn tại của số Căn cước công dân trong hệ thống.
     *
     * @param citizenId số CCCD cần kiểm tra.
     * @return true nếu đã tồn tại, ngược lại trả về false.
     */
    boolean existsByCitizenId(String citizenId);

    /**
     * Kiểm tra sự tồn tại của số tài khoản trong hệ thống.
     *
     * @param accountNumber số tài khoản cần kiểm tra.
     * @return true nếu đã tồn tại, ngược lại trả về false.
     */
    boolean existsByAccountNumber(String accountNumber);
}
