package com.ex03.controller;

import com.ex03.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam double amount, @RequestParam(required = false) String otp) {
        return transactionService.withdraw(amount, otp);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String toUser, @RequestParam double amount, @RequestParam(required = false) String otp) {
        return transactionService.transfer(toUser, amount, otp);
    }

    @GetMapping("/balance")
    public String getBalance() {
        return transactionService.getBalance();
    }
}
