package com.vx.vxbank.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResponseDTO(
        UUID accountId,
        UUID userId,
        String accountNumber,
        BigDecimal balance
) {
}
