package com.example.posjamu.controller;

import com.example.posjamu.entity.Supplier;
import com.example.posjamu.repository.SupplierRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/supplier")
public class SupplierController {
    private final SupplierRepository repository;
    public SupplierController(SupplierRepository repository) { this.repository = repository; }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("supplierList", repository.findAll());
        return "supplier/index";
    }

    @GetMapping("/tambah")
    public String tambah(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "supplier/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("supplier", repository.findById(id).orElseThrow());
        return "supplier/form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Supplier supplier) {
        repository.save(supplier);
        return "redirect:/supplier";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/supplier";
    }
}
