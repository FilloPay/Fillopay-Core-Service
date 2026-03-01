package com.fillopay.fillopay_core.wallet.Dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WalletDTO {

    @NotNull
    private Long userId;

    @DecimalMin("0.0")
    private BigDecimal balance;

    @NotBlank
    private String currency;
}
