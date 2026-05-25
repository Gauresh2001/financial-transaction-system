package com.finance.scheduler;


import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ReconciliationScheduler {

    @Scheduled(cron = "0 0 0 * * *")
    public void dailyReconciliation() {
        log.info("Daily reconciliation job executed");
    }
}
