package com.rothurtech.restdemo.asyncservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {

    private static final Logger logger =
            LoggerFactory.getLogger(AsyncService.class);

    @Async
    public void auditLog(Long userId) {
        logger.info("Async audit started for user {}", userId);

        try {
            Thread.sleep(5000); // 模拟耗时操作
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("Async audit finished for user {}", userId);
    }
}