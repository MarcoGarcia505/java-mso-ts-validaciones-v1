package com.trainibit.mso_ts_validaciones_v1.dto.external;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class HealthInsuranceResponse {
    private List<HealthInsuranceDataResponse> seguros;

    public HealthInsuranceResponse(List<HealthInsuranceDataResponse> seguros) {
        this.seguros = seguros;
    }
}