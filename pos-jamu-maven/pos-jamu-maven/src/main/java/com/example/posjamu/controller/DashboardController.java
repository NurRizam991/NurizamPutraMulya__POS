package com.example.posjamu.controller;

import com.example.posjamu.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;

@Controller
public class DashboardController {
    private final ProdukRepository produkRepository;
    private final CustomerRepository customerRepository;
    private final SupplierRepository supplierRepository;
    private final PenjualanRepository penjualanRepository;

    public DashboardController(ProdukRepository produkRepository, CustomerRepository customerRepository, SupplierRepository supplierRepository, PenjualanRepository penjualanRepository) {
        this.produkRepository = produkRepository;
        this.customerRepository = customerRepository;
        this.supplierRepository = supplierRepository;
        this.penjualanRepository = penjualanRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("jumlahProduk", produkRepository.count());
        model.addAttribute("jumlahCustomer", customerRepository.count());
        model.addAttribute("jumlahSupplier", supplierRepository.count());
        model.addAttribute("jumlahTransaksi", penjualanRepository.count());
        model.addAttribute("totalOmzet", penjualanRepository.totalOmzet() == null ? BigDecimal.ZERO : penjualanRepository.totalOmzet());
        model.addAttribute("produkTerbaru", produkRepository.findAll());
        return "dashboard";
    }
}
