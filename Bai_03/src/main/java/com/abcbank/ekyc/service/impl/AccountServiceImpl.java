package com.abcbank.ekyc.service.impl;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;
import com.abcbank.ekyc.entity.Account;
import com.abcbank.ekyc.entity.AccountStatus;
import com.abcbank.ekyc.exception.EkycException;
import com.abcbank.ekyc.repository.AccountRepository;
import com.abcbank.ekyc.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Random;

/**
 * Lớp triển khai các nghiệp vụ quản lý tài khoản khách hàng.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final Random random = new Random();

    /**
     * Hàm khởi tạo tiêm dependency cho AccountRepository.
     *
     * @param accountRepository repository xử lý tài khoản.
     */
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /**
     * Thực hiện nghiệp vụ đăng ký mở tài khoản mới của khách hàng.
     * Kiểm tra tính duy nhất của SĐT, Email và Số CCCD.
     * Sinh số tài khoản ngẫu nhiên độc bản và lưu thông tin vào CSDL ở trạng thái PENDING.
     *
     * @param request dữ liệu yêu cầu đăng ký mở tài khoản.
     * @return kết quả đăng ký tài khoản gồm ID, Số tài khoản và Trạng thái.
     */
    @Override
    @Transactional
    public AccountRegistrationResponse registerAccount(AccountRegistrationRequest request) {
        // 1. Kiểm tra nghiệp vụ: Ràng buộc trùng lặp (Quy tắc BR-05 & BR-06 từ SRS)
        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new EkycException("Số điện thoại này đã được đăng ký tài khoản trong hệ thống ABC Bank", HttpStatus.CONFLICT);
        }

        if (accountRepository.existsByEmail(request.getEmail())) {
            throw new EkycException("Địa chỉ Email này đã được đăng ký tài khoản trong hệ thống ABC Bank", HttpStatus.CONFLICT);
        }

        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new EkycException("Số Căn cước công dân (CCCD) này đã được sử dụng mở tài khoản", HttpStatus.CONFLICT);
        }

        // 2. Sinh số tài khoản thanh toán ngẫu nhiên và đảm bảo tính độc bản
        String uniqueAccountNumber = generateUniqueAccountNumber();

        // 3. Khởi tạo đối tượng Entity và lưu trữ thông tin đăng ký ban đầu
        // Theo luồng nghiệp vụ eKYC, tài khoản đăng ký bước 1 sẽ lưu ở trạng thái PENDING (Chờ kích hoạt)
        // và sẽ được chuyển sang ACTIVE sau khi hoàn tất các bước eKYC OCR và Face Matching thành công.
        Account account = Account.builder()
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .accountNumber(uniqueAccountNumber)
                .status(AccountStatus.PENDING)
                .build();

        Account savedAccount = accountRepository.save(account);

        // 4. Ánh xạ dữ liệu sang DTO phản hồi trả về cho người dùng
        return AccountRegistrationResponse.builder()
                .accountId(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus())
                .build();
    }

    /**
     * Phương thức nội bộ sinh số tài khoản ngân hàng ngẫu nhiên gồm 10 chữ số.
     * Đảm bảo kiểm tra trong CSDL không trùng lặp số tài khoản cũ.
     *
     * @return chuỗi số tài khoản độc bản.
     */
    private String generateUniqueAccountNumber() {
        String accountNumber;
        boolean isDuplicate;
        do {
            // Định dạng số tài khoản bắt đầu bằng đầu số "90" của Ngân hàng số ABC Bank
            long suffix = 10000000L + random.nextInt(90000000); // Sinh 8 chữ số ngẫu nhiên
            accountNumber = "90" + suffix;
            isDuplicate = accountRepository.existsByAccountNumber(accountNumber);
        } while (isDuplicate); // Nếu trùng lặp thì lặp lại sinh số khác
        
        return accountNumber;
    }
}
