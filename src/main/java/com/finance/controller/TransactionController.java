package com.finance.controller;


import com.finance.dto.TransactionRequest;
import com.finance.dto.TransactionResponse;
import com.finance.dto.TransferRequest;
import com.finance.entity.Transaction;
import com.finance.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/debit")
    public TransactionResponse debit(@Valid @RequestBody TransactionRequest request) {
        return transactionService.debit(request);
    }

    @PostMapping("/credit")
    public TransactionResponse credit(@Valid @RequestBody TransactionRequest request) {
        return transactionService.credit(request);
    }

    @PostMapping("/transfer")
    public TransactionResponse transfer(@Valid @RequestBody TransferRequest request) {
        return transactionService.transfer(request);
    }

    @GetMapping("/{id}")
    public Transaction get(@PathVariable String id) {
        return transactionService.getTransaction(id);
    }

    @GetMapping("/history")
    public Page<Transaction> history(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        return transactionService.history(page, size);
    }
}
