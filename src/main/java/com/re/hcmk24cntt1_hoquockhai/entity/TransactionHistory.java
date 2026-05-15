package com.re.hcmk24cntt1_hoquockhai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Câu 2: Entity TransactionHistory (Biên lai giao dịch)
 * - Mã biên lai: khóa chính tự động tăng
 * - Số tiền giao dịch
 * - Khóa ngoại trỏ về Wallet với tên cột là wallet_id
 */
@Entity
@Table(name = "transaction_histories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal amount;

    /**
     * Quan hệ Nhiều-1: Nhiều Biên lai thuộc về 1 Ví
     * - @JoinColumn(name = "wallet_id"): Tên cột khóa ngoại trong database
     */
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}
