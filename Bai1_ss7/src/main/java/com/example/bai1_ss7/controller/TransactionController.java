package com.example.bai1_ss7.controller;

import com.example.bai1_ss7.Service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/pay")
    public String pay() {

        transactionService.processPayment("123456", 500);

        return "Thanh toán thành công";
    }
}
