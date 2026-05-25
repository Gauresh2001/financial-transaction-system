package com.finance.service;

import com.finance.entity.TransactionAudit;
import com.finance.repository.TransactionAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final TransactionAuditRepository auditRepository;

    public void log(String transactionId, String eventType, String message) {
        auditRepository.save(TransactionAudit.builder()
                .transactionId(transactionId)
                .eventType(eventType)
                .message(message)
                .build());
    }
}
