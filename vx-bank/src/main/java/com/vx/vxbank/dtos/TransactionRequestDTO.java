package com.vx.vxbank.dtos;

import com.vx.vxbank.enums.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionRequestDTO(
        UUID sourceAccountId,
        UUID destinationAccountId,
        BigDecimal amount,
        TransactionType transactionType,
        String description
) {
}
