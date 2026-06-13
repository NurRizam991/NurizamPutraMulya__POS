package com.example.posjamu.repository;

import com.example.posjamu.entity.Produk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdukRepository extends JpaRepository<Produk, Long> {
    List<Produk> findByNamaContainingIgnoreCaseOrKodeContainingIgnoreCase(String nama, String kode);
}
