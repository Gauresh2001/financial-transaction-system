package com.finance.service;

import com.finance.entity.FraudRule;
import com.finance.exception.BusinessException;
import com.finance.repository.FraudRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class FraudService {

    private final FraudRuleRepository fraudRuleRepository;

    public void validate(BigDecimal amount) {
        for (FraudRule rule : fraudRuleRepository.findByEnabledTrue()) {
            if (amount.compareTo(rule.getMaxAmountLimit()) > 0) {
                throw new BusinessException("Fraud rule triggered: " + rule.getRuleName());
            }
        }
    }
}
