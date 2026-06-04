package com.vx.vxbank.dtos;

import com.vx.vxbank.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionResponseDTO(
        UUID transactionId,
        UUID sourceAccountId,
        UUID destinationAccountId,
        BigDecimal amount,
        TransactionType transactionType,
        String description,
        LocalDateTime createdAt
) {
}
