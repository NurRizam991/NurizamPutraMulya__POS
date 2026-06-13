package com.example.posjamu.controller;

import com.example.posjamu.entity.Produk;
import com.example.posjamu.repository.ProdukRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produk")
public class ProdukController {
    private final ProdukRepository repository;
    public ProdukController(ProdukRepository repository) { this.repository = repository; }

    @GetMapping
    public String index(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("produkList", q == null || q.isBlank() ? repository.findAll() : repository.findByNamaContainingIgnoreCaseOrKodeContainingIgnoreCase(q, q));
        model.addAttribute("q", q);
        return "produk/index";
    }

    @GetMapping("/tambah")
    public String tambah(Model model) {
        model.addAttribute("produk", new Produk());
        return "produk/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("produk", repository.findById(id).orElseThrow());
        return "produk/form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Produk produk) {
        repository.save(produk);
        return "redirect:/produk";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/produk";
    }
}
