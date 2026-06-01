package com.crazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Schema(
        name = "Accounts",
        description = "Holder to store account details such as account number, account type, and branch address. This DTO is used for transferring account information between the client and server."
)
public class AccountsDto {

    @NotEmpty(message = "Account number cannot be empty")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Account number must be 10 digits")
    @Schema(
            example = "1234567890",
            description = "A unique 10-digit number assigned to each account."
    )
    private Long accountNumber;

    @NotEmpty(message = "Account type cannot be empty")
    @Schema(
            example = "Savings",
            description = "The type of account, such as 'Savings' or 'Checking'."
    )
    private String accountType;

    @NotEmpty(message = "Branch address cannot be empty")
    @Schema(
            example = "123 Main Street, New York",
            description = "The address of the branch where the account is held."
    )
    private String branchAddress;
}
