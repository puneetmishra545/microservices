package com.crazybytes.accounts.controller;

import com.crazybytes.accounts.dto.AccountsContactInfoDto;
import com.crazybytes.accounts.dto.CustomerDto;
import com.crazybytes.accounts.dto.ErrorResponseDto;
import com.crazybytes.accounts.dto.ResponseDto;
import com.crazybytes.accounts.service.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.crazybytes.accounts.constants.AccountsConstant.*;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
//@AllArgsConstructor
@Validated
@Tag(
        name = "Accounts",
        description = "API for managing customer accounts, including creation, retrieval, updating, and deletion"
)
public class AccountsController {

    private final IAccountService accountService;
    private final Environment environment;
    private final AccountsContactInfoDto accountsContactInfoDto;

    @Value("${build.version}")
    private String buildVersion;


    public AccountsController(IAccountService accountService, Environment environment, AccountsContactInfoDto accountsContactInfoDto) {
        this.accountService = accountService;
        this.environment = environment;
        this.accountsContactInfoDto = accountsContactInfoDto;
    }

    @PostMapping("/create")
    @Operation(
            description = "Create a new customer account with the provided details. The request body must include the customer's name, email, mobile number, and account information. The API will validate the input and return a success message upon successful account creation.",
            summary = "Create a new customer account"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = STATUS_201,
                    description = MESSAGE_201
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Bad Request - Invalid input data",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {

        accountService.createAccount(customerDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(STATUS_201, MESSAGE_201));
    }

    @GetMapping("/fetch")
    @Operation(
            summary = "Fetch customer account details by mobile number",
            description = "Retrieve the details of a customer account using their mobile number."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = STATUS_200,
                    description = MESSAGE_200
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<CustomerDto> fetchAccountByMobileNumber(@RequestParam @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
                                                                      String mobileNumber) {

        CustomerDto customerDto = accountService.fetchAccountByMobileNumber(mobileNumber);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerDto);
    }

    @PutMapping("/update")
    @Operation(
            summary = "Update existing customer account details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = STATUS_200,
                    description = MESSAGE_200
            ),
            @ApiResponse(
                    responseCode = STATUS_417,
                    description = MESSAGE_417_UPDATE
            ),
            @ApiResponse(
                    responseCode = STATUS_500,
                    description = MESSAGE_500,
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto) {
        boolean isUpdated = accountService.updateAccount(customerDto);

        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(STATUS_200, MESSAGE_200));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(STATUS_417, MESSAGE_417_UPDATE));
        }
    }

    @DeleteMapping("/delete")
    @Operation(
            summary = "Delete a customer account by mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = STATUS_200,
                    description = MESSAGE_200
            ),
            @ApiResponse(
                    responseCode = STATUS_417,
                    description = MESSAGE_417_DELETE
            ),
            @ApiResponse(
                    responseCode = STATUS_500,
                    description = MESSAGE_500,
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    public ResponseEntity<ResponseDto> deleteAccountDetails(@RequestParam @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
                                                                String mobileNumber) {
        boolean isDeleted = accountService.deleteAccount(mobileNumber);
        if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(STATUS_200, MESSAGE_200));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(STATUS_417, MESSAGE_417_DELETE));
        }
    }

    @GetMapping("/build-info")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.ok(buildVersion);
    }

    @GetMapping("/java-version")
    public ResponseEntity<String> getJavaVersion() {
        return ResponseEntity.ok(environment.getProperty("JAVA_HOME"));
    }

    @GetMapping("/contact-info")
    public ResponseEntity<AccountsContactInfoDto> getContactInfo() {
        return ResponseEntity.ok(accountsContactInfoDto);
    }
}
