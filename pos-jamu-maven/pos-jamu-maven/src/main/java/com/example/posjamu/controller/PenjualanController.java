package com.example.posjamu.controller;

import com.example.posjamu.dto.ItemPenjualanRequest;
import com.example.posjamu.entity.Penjualan;
import com.example.posjamu.repository.CustomerRepository;
import com.example.posjamu.repository.PenjualanRepository;
import com.example.posjamu.repository.ProdukRepository;
import com.example.posjamu.service.PenjualanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/penjualan")
public class PenjualanController {
    private final ProdukRepository produkRepository;
    private final CustomerRepository customerRepository;
    private final PenjualanRepository penjualanRepository;
    private final PenjualanService penjualanService;

    public PenjualanController(ProdukRepository produkRepository, CustomerRepository customerRepository, PenjualanRepository penjualanRepository, PenjualanService penjualanService) {
        this.produkRepository = produkRepository;
        this.customerRepository = customerRepository;
        this.penjualanRepository = penjualanRepository;
        this.penjualanService = penjualanService;
    }

    @GetMapping("/kasir")
    public String kasir(Model model) {
        model.addAttribute("produkList", produkRepository.findAll());
        model.addAttribute("customerList", customerRepository.findAll());
        return "penjualan/kasir";
    }

    @PostMapping("/simpan")
    public String simpan(@RequestParam(required = false) Long customerId,
                         @RequestParam BigDecimal bayar,
                         @RequestParam("produkId") List<Long> produkIds,
                         @RequestParam("qty") List<Integer> qtyList,
                         RedirectAttributes redirectAttributes) {
        try {
            List<ItemPenjualanRequest> items = new ArrayList<>();
            for (int i = 0; i < produkIds.size(); i++) {
                ItemPenjualanRequest item = new ItemPenjualanRequest();
                item.setProdukId(produkIds.get(i));
                item.setQty(qtyList.get(i));
                items.add(item);
            }
            Penjualan penjualan = penjualanService.simpan(customerId, bayar, items);
            redirectAttributes.addFlashAttribute("success", "Transaksi berhasil disimpan. Nota: " + penjualan.getNomorNota());
            return "redirect:/penjualan/detail/" + penjualan.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/penjualan/kasir";
        }
    }

    @GetMapping("/riwayat")
    public String riwayat(Model model) {
        model.addAttribute("penjualanList", penjualanRepository.findAll());
        return "penjualan/riwayat";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("penjualan", penjualanRepository.findById(id).orElseThrow());
        return "penjualan/detail";
    }
}
