package com.crazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
@Schema(
        name = "Customer",
        description = "Holder to store customer details such as name, email, mobile number, and associated account information. This DTO is used for transferring customer data between the client and server during account creation and retrieval operations."
)
public class CustomerDto {

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 2, max = 30, message = "Name must be between 2 and 30 characters")
    @Schema(
            example = "John Doe",
            description = "The full name of the customer, which must be between 2 and 30 characters long."
    )
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    @Schema(
            example = "john.doe@crazybytes",
            description = "The email address of the customer, which must be a valid email format."
    )
    private String email;

    @NotEmpty
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile number must be 10 digits")
    @Schema(
            example = "1234567890",
            description = "The mobile number of the customer, which must be a 10-digit number without any spaces or special characters."
    )
    private String mobileNumber;

    @Schema(
            name = "Accounts",
            description = "An object containing the account details associated with the customer, including account number, account type, and branch address."
    )
    private AccountsDto accountsDto;
}
