package dev.gustavvocruzz.walletX.dtos.request;

import dev.gustavvocruzz.walletX.entity.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionFilterRequest(
        TransactionStatus status,
        LocalDate from,
        LocalDate to,
        BigDecimal minAmount,
        BigDecimal maxAmount
) {
}
