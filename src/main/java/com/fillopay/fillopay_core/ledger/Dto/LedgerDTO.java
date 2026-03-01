package com.fillopay.fillopay_core.ledger.Dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LedgerDTO {

    @NotNull
    private String entryType; // DEBIT or CREDIT

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal amount;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal balanceAfter;

    private String description;
}
