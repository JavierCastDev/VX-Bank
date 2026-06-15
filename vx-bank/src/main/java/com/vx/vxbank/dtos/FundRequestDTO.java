package com.vx.vxbank.dtos;

import com.vx.vxbank.enums.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public record FundRequestDTO(
        UUID destinationAccountId,
        BigDecimal amount
) {
}
