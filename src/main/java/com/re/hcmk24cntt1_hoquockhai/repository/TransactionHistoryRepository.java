package com.re.hcmk24cntt1_hoquockhai.repository;

import com.re.hcmk24cntt1_hoquockhai.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Câu 3: Interface TransactionHistoryRepository
 * Kế thừa JpaRepository để có sẵn các hàm CRUD cơ bản
 */
@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {

    /**
     * 1. Method Query (Truy vấn bằng tên hàm):
     *    Tìm tất cả biên lai theo wallet_id, có hỗ trợ phân trang (Pageable)
     *    → Spring Data JPA tự tạo câu SQL dựa vào tên hàm: findBy + Wallet + Id
     *    → Trả về Page<TransactionHistory> để hỗ trợ lật trang
     */
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    /**
     * 2. Custom Query (Dùng HQL):
     *    Lấy danh sách biên lai có số tiền giao dịch lớn hơn giá trị truyền vào
     *    → Sử dụng @Query với HQL (Hibernate Query Language)
     *    → :amount là tham số do người dùng truyền vào qua @Param
     */
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findByAmountGreaterThan(@Param("amount") BigDecimal amount);
}
