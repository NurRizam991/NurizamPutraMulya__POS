package com.example.posjamu.dto;

public class ItemPenjualanRequest {
    private Long produkId;
    private Integer qty;

    public Long getProdukId() { return produkId; }
    public void setProdukId(Long produkId) { this.produkId = produkId; }
    public Integer getQty() { return qty; }
    public void setQty(Integer qty) { this.qty = qty; }
}
