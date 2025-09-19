package com.trainibit.mso_ts_validaciones_v1.error.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data // getters and setters
@AllArgsConstructor // constructor with all arguments
@NoArgsConstructor // constructor without arguments
public class ErrorResponse {
    private Integer codigo;
    private String mensaje;
}
