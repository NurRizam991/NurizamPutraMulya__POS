package com.example.posjamu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "penjualan")
public class Penjualan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomorNota;
    private LocalDateTime tanggal;

    @ManyToOne
    private Customer customer;

    @Column(precision = 14, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Column(precision = 14, scale = 2)
    private BigDecimal bayar = BigDecimal.ZERO;

    @Column(precision = 14, scale = 2)
    private BigDecimal kembalian = BigDecimal.ZERO;

    @OneToMany(mappedBy = "penjualan", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PenjualanDetail> details = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomorNota() { return nomorNota; }
    public void setNomorNota(String nomorNota) { this.nomorNota = nomorNota; }
    public LocalDateTime getTanggal() { return tanggal; }
    public void setTanggal(LocalDateTime tanggal) { this.tanggal = tanggal; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public BigDecimal getBayar() { return bayar; }
    public void setBayar(BigDecimal bayar) { this.bayar = bayar; }
    public BigDecimal getKembalian() { return kembalian; }
    public void setKembalian(BigDecimal kembalian) { this.kembalian = kembalian; }
    public List<PenjualanDetail> getDetails() { return details; }
    public void setDetails(List<PenjualanDetail> details) { this.details = details; }
}
