package com.example.java_web_ss14_b1.repository;

import com.example.java_web_ss14_b1.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}