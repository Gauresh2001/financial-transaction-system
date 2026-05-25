package com.finance.controller;


import com.finance.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final TransactionRepository transactionRepository;

    @GetMapping("/metrics")
    public Map<String, Object> metrics() {
        return Map.of(
                "totalTransactions", transactionRepository.count()
        );
    }
}
