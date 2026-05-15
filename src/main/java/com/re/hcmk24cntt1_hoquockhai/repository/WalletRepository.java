package com.re.hcmk24cntt1_hoquockhai.repository;

import com.re.hcmk24cntt1_hoquockhai.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
