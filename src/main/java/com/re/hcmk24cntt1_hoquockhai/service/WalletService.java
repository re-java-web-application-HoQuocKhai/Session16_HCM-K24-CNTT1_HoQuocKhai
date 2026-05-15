package com.re.hcmk24cntt1_hoquockhai.service;

import com.re.hcmk24cntt1_hoquockhai.entity.Wallet;
import com.re.hcmk24cntt1_hoquockhai.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Câu 4: WalletService - Đảm bảo an toàn Giao dịch bằng @Transactional
 */
@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    /**
     * Hàm 1: transferMoney - Chuyển tiền từ Ví A sang Ví B
     *
     * @Transactional: Đảm bảo tính nguyên tử (Atomicity)
     * → Nếu bất kỳ bước nào trong hàm ném RuntimeException,
     *   Spring sẽ tự động ROLLBACK toàn bộ thay đổi trong database
     * → Tiền ở Ví A sẽ được hoàn trả nguyên vẹn như chưa có gì xảy ra
     */
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        // Bước 1: Lấy Ví A ra và trừ tiền
        Wallet walletA = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Ví A với ID: " + fromWalletId));
        walletA.setBalance(walletA.getBalance().subtract(amount));
        walletRepository.save(walletA);

        // ===== GIẢ LẬP LỖI: Quăng RuntimeException ngay sau khi Ví A vừa bị trừ tiền =====
        // Mô phỏng tình huống hệ thống lỗi / ngắt mạng giữa chừng
        // → @Transactional sẽ tự động ROLLBACK → tiền Ví A được hoàn trả
        throw new RuntimeException("Giả lập lỗi hệ thống! Giao dịch bị gián đoạn giữa chừng.");

        // Bước 2: Lấy Ví B ra và cộng tiền (code này sẽ KHÔNG được thực thi do lỗi ở trên)
        // Wallet walletB = walletRepository.findById(toWalletId)
        //         .orElseThrow(() -> new RuntimeException("Không tìm thấy Ví B với ID: " + toWalletId));
        // walletB.setBalance(walletB.getBalance().add(amount));
        // walletRepository.save(walletB);
    }

    /**
     * Hàm 2: saveSystemLog - Ghi lại lịch sử lỗi của hệ thống
     *
     * @Transactional(propagation = Propagation.REQUIRES_NEW):
     * → LUÔN tạo một Transaction MỚI TINH và HOÀN TOÀN ĐỘC LẬP
     * → Cho dù hàm transferMoney đang bị lỗi và Rollback,
     *   Transaction của hàm này vẫn được COMMIT thành công
     * → Đảm bảo log lỗi luôn được ghi lại, không bị mất
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        // Giả mã: Ghi log lỗi vào database
        // SystemLog log = new SystemLog();
        // log.setMessage(message);
        // log.setCreatedAt(LocalDateTime.now());
        // systemLogRepository.save(log);
        System.out.println("[SYSTEM LOG] " + message);
    }
}
