package com.example.posjamu.repository;

import com.example.posjamu.entity.Penjualan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;

public interface PenjualanRepository extends JpaRepository<Penjualan, Long> {
    @Query("select coalesce(sum(p.total), 0) from Penjualan p")
    BigDecimal totalOmzet();
}
