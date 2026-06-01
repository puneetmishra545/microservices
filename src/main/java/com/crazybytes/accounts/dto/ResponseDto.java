package com.crazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
@Schema(
        name = "Response",
        description = "Response returned to the user"
)
public class ResponseDto {
    private String statusCode;
    private String statusMsg;
}
