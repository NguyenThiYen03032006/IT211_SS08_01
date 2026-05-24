package com.it211_ss08_01.aspect;

import com.it211_ss08_01.model.entity.InventoryLog;
import com.it211_ss08_01.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("""
        execution(* com.it211_ss08_01.service.ProductService.stock*(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockActivity(JoinPoint joinPoint,
                                 String sku,
                                 Integer quantity,
                                 String username,
                                 String role) {

        String action =
                joinPoint.getSignature().getName();

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);

        log.setDetail(
                "User: " + username +
                        " performed " + action +
                        " successfully. Quantity changed: "
                        + quantity
        );

        logRepository.save(log);
    }
}