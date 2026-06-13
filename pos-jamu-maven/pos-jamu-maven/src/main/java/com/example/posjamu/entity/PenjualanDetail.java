package com.example.posjamu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "penjualan_detail")
public class PenjualanDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Penjualan penjualan;

    @ManyToOne
    private Produk produk;

    private Integer qty;

    @Column(precision = 14, scale = 2)
    private BigDecimal harga;

    @Column(precision = 14, scale = 2)
    private BigDecimal subtotal;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Penjualan getPenjualan() { return penjualan; }
    public void setPenjualan(Penjualan penjualan) { this.penjualan = penjualan; }
    public Produk getProduk() { return produk; }
    public void setProduk(Produk produk) { this.produk = produk; }
    public Integer getQty() { return qty; }
    public void setQty(Integer qty) { this.qty = qty; }
    public BigDecimal getHarga() { return harga; }
    public void setHarga(BigDecimal harga) { this.harga = harga; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}
