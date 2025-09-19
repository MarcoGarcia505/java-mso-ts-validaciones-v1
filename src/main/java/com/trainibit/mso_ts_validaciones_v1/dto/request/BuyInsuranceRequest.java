package com.trainibit.mso_ts_validaciones_v1.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BuyInsuranceRequest {
    @Positive
    private Integer idSeguro;
    @Valid
    private UserRequest cliente;
}
