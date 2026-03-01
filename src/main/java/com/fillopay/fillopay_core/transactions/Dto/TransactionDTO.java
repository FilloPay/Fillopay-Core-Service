package com.fillopay.fillopay_core.transactions.Dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDTO {

    @NotNull
    private String type; // CREDIT or DEBIT

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    private String reference; // optional
}
