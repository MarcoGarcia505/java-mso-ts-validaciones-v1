package com.trainibit.mso_ts_validaciones_v1.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class UserRequest {
    @NotBlank
    private String nombre;
    @NotBlank
    private String apellidoPaterno;
    private String apellidoMaterno;
    @NotNull
    @Past
    private Date fechaNacimiento;
    @Positive
    @NotNull
    private Integer idGenero;
}
