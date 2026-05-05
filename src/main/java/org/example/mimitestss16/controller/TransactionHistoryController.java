package org.example.mimitestss16.controller;

import org.example.mimitestss16.entity.TransactionHistory;
import org.example.mimitestss16.repository.TransactionHistoryRepository;
import org.example.mimitestss16.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
public class TransactionHistoryController {

    @Autowired
    private TransactionHistoryRepository historyRepository;
    private WalletRepository walletRepository;
    @GetMapping
    public String home(
            Model model,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "name") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {

        int size = 2;

        Pageable pageable = PageRequest.of(page, size);

        Page<TransactionHistory> historyRepositoryPage=historyRepository.findAll(pageable);

        model.addAttribute("historyRepository", historyRepositoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", historyRepositoryPage.getTotalPages());
        model.addAttribute("totalItems", historyRepositoryPage.getTotalElements());

        return "home";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") Long id){
        historyRepository.deleteById(id);
        return "redirect:/";
    }
}