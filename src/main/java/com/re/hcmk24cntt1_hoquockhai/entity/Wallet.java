package com.re.hcmk24cntt1_hoquockhai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * Câu 2: Entity Wallet (Ví tiền)
 * - Mã ví: khóa chính tự động tăng
 * - Số dư hiện tại
 * - Quan hệ 1-Nhiều với TransactionHistory (Lazy + Cascade xóa dây chuyền)
 */
@Entity
@Table(name = "wallets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal balance;

    /**
     * Quan hệ 1-Nhiều: Một Ví có nhiều Biên lai
     * - fetch = FetchType.LAZY: Trì hoãn tải → chỉ tải danh sách biên lai khi thực sự truy cập
     * - cascade = CascadeType.ALL + orphanRemoval: Xóa dây chuyền → xóa Ví thì tự động xóa toàn bộ Biên lai
     * - mappedBy = "wallet": Phía TransactionHistory là chủ sở hữu quan hệ (có khóa ngoại)
     */
    @OneToMany(mappedBy = "wallet", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TransactionHistory> transactionHistories;
}
