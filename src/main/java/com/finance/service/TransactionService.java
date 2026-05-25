package com.finance.service;


import com.finance.dto.TransactionRequest;
import com.finance.dto.TransactionResponse;
import com.finance.dto.TransferRequest;
import com.finance.entity.Account;
import com.finance.entity.Transaction;
import com.finance.enums.TransactionStatus;
import com.finance.enums.TransactionType;
import com.finance.exception.BusinessException;
import com.finance.exception.ResourceNotFoundException;
import com.finance.repository.AccountRepository;
import com.finance.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;

    private final FraudService fraudService;

    private final AuditService auditService;

    // Kafka disabled temporarily
    // private final KafkaEventProducer kafkaEventProducer;

    @Transactional
    public TransactionResponse debit(TransactionRequest request) {

        return transactionRepository
                .findByIdempotencyKey(request.getIdempotencyKey())
                .map(this::toResponse)
                .orElseGet(() -> processDebit(request));
    }

    private TransactionResponse processDebit(TransactionRequest request) {

        fraudService.validate(request.getAmount());

        Account account = getAccount(request.getAccountId());

        if (account.getBalance().compareTo(request.getAmount()) < 0) {

            throw new BusinessException("Insufficient balance");
        }

        Transaction transaction = createTransaction(
                account.getAccountId(),
                null,
                request.getAmount(),
                request.getCurrency(),
                TransactionType.DEBIT,
                request.getIdempotencyKey()
        );

        account.setBalance(
                account.getBalance().subtract(request.getAmount())
        );

        accountRepository.save(account);

        transaction.setStatus(TransactionStatus.SUCCESS);

        transactionRepository.save(transaction);

        auditService.log(
                transaction.getTransactionId(),
                "DEBIT_SUCCESS",
                "Debit completed successfully"
        );

        // Kafka disabled
        // kafkaEventProducer.publishSuccessEvent(transaction.getTransactionId());

        return toResponse(transaction);
    }

    @Transactional
    public TransactionResponse credit(TransactionRequest request) {

        return transactionRepository
                .findByIdempotencyKey(request.getIdempotencyKey())
                .map(this::toResponse)
                .orElseGet(() -> processCredit(request));
    }

    private TransactionResponse processCredit(TransactionRequest request) {

        fraudService.validate(request.getAmount());

        Account account = getAccount(request.getAccountId());

        Transaction transaction = createTransaction(
                null,
                account.getAccountId(),
                request.getAmount(),
                request.getCurrency(),
                TransactionType.CREDIT,
                request.getIdempotencyKey()
        );

        account.setBalance(
                account.getBalance().add(request.getAmount())
        );

        accountRepository.save(account);

        transaction.setStatus(TransactionStatus.SUCCESS);

        transactionRepository.save(transaction);

        auditService.log(
                transaction.getTransactionId(),
                "CREDIT_SUCCESS",
                "Credit completed successfully"
        );

        // Kafka disabled
        // kafkaEventProducer.publishSuccessEvent(transaction.getTransactionId());

        return toResponse(transaction);
    }

    @Transactional
    public TransactionResponse transfer(TransferRequest request) {

        return transactionRepository
                .findByIdempotencyKey(request.getIdempotencyKey())
                .map(this::toResponse)
                .orElseGet(() -> processTransfer(request));
    }

    private TransactionResponse processTransfer(TransferRequest request) {

        fraudService.validate(request.getAmount());

        Account from = getAccount(request.getFromAccountId());

        Account to = getAccount(request.getToAccountId());

        if (from.getBalance().compareTo(request.getAmount()) < 0) {

            throw new BusinessException("Insufficient balance");
        }

        Transaction transaction = createTransaction(
                from.getAccountId(),
                to.getAccountId(),
                request.getAmount(),
                request.getCurrency(),
                TransactionType.TRANSFER,
                request.getIdempotencyKey()
        );

        from.setBalance(
                from.getBalance().subtract(request.getAmount())
        );

        to.setBalance(
                to.getBalance().add(request.getAmount())
        );

        accountRepository.save(from);

        accountRepository.save(to);

        transaction.setStatus(TransactionStatus.SUCCESS);

        transactionRepository.save(transaction);

        auditService.log(
                transaction.getTransactionId(),
                "TRANSFER_SUCCESS",
                "Transfer completed successfully"
        );

        // Kafka disabled
        // kafkaEventProducer.publishSuccessEvent(transaction.getTransactionId());

        return toResponse(transaction);
    }

    public Transaction getTransaction(String id) {

        return transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found"));
    }

    public Page<Transaction> history(int page, int size) {

        return transactionRepository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by("createdAt").descending()
                )
        );
    }

    private Account getAccount(Long id) {

        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found"));
    }

    private Transaction createTransaction(
            Long fromAccount,
            Long toAccount,
            BigDecimal amount,
            String currency,
            TransactionType type,
            String idempotencyKey
    ) {

        Transaction transaction = Transaction.builder()
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(amount)
                .currency(currency)
                .type(type)
                .status(TransactionStatus.PROCESSING)
                .idempotencyKey(idempotencyKey)
                .build();

        return transactionRepository.save(transaction);
    }

    private TransactionResponse toResponse(Transaction transaction) {

        return TransactionResponse.builder()
                .transactionId(transaction.getTransactionId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .message("Transaction processed successfully")
                .build();
    }
}
