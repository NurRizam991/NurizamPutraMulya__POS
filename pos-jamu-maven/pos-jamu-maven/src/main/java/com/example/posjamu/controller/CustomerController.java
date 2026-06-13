package com.example.posjamu.controller;

import com.example.posjamu.entity.Customer;
import com.example.posjamu.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")
public class CustomerController {
    private final CustomerRepository repository;
    public CustomerController(CustomerRepository repository) { this.repository = repository; }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("customerList", repository.findAll());
        return "customer/index";
    }

    @GetMapping("/tambah")
    public String tambah(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("customer", repository.findById(id).orElseThrow());
        return "customer/form";
    }

    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Customer customer) {
        repository.save(customer);
        return "redirect:/customer";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/customer";
    }
}
