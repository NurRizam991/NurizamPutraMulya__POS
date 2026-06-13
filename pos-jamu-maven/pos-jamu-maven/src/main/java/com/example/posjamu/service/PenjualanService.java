package com.example.posjamu.service;

import com.example.posjamu.dto.ItemPenjualanRequest;
import com.example.posjamu.entity.*;
import com.example.posjamu.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PenjualanService {
    private final PenjualanRepository penjualanRepository;
    private final ProdukRepository produkRepository;
    private final CustomerRepository customerRepository;

    public PenjualanService(PenjualanRepository penjualanRepository, ProdukRepository produkRepository, CustomerRepository customerRepository) {
        this.penjualanRepository = penjualanRepository;
        this.produkRepository = produkRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Penjualan simpan(Long customerId, BigDecimal bayar, List<ItemPenjualanRequest> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Item penjualan masih kosong");
        }

        Penjualan penjualan = new Penjualan();
        penjualan.setTanggal(LocalDateTime.now());
        penjualan.setNomorNota("JM-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        penjualan.setBayar(bayar == null ? BigDecimal.ZERO : bayar);

        if (customerId != null) {
            Customer customer = customerRepository.findById(customerId).orElse(null);
            penjualan.setCustomer(customer);
        }

        BigDecimal total = BigDecimal.ZERO;
        for (ItemPenjualanRequest item : items) {
            if (item.getProdukId() == null || item.getQty() == null || item.getQty() <= 0) continue;
            Produk produk = produkRepository.findById(item.getProdukId())
                    .orElseThrow(() -> new IllegalArgumentException("Produk tidak ditemukan"));
            if (produk.getStok() < item.getQty()) {
                throw new IllegalArgumentException("Stok " + produk.getNama() + " tidak cukup");
            }

            BigDecimal subtotal = produk.getHargaJual().multiply(BigDecimal.valueOf(item.getQty()));
            PenjualanDetail detail = new PenjualanDetail();
            detail.setPenjualan(penjualan);
            detail.setProduk(produk);
            detail.setQty(item.getQty());
            detail.setHarga(produk.getHargaJual());
            detail.setSubtotal(subtotal);
            penjualan.getDetails().add(detail);

            produk.setStok(produk.getStok() - item.getQty());
            produkRepository.save(produk);
            total = total.add(subtotal);
        }

        penjualan.setTotal(total);
        penjualan.setKembalian(penjualan.getBayar().subtract(total));
        return penjualanRepository.save(penjualan);
    }
}
