package com.trainibit.mso_ts_validaciones_v1.dto.external;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RequirementsHealthInsuranceResponse {
    private Integer minAge;
    private Integer maxAge;
    private List<Integer> idGenders;

    public RequirementsHealthInsuranceResponse(Integer minAge, Integer maxAge, List<Integer> idGenders) {
        this.minAge = minAge;
        this.maxAge = maxAge;
        this.idGenders = idGenders;
    }
}
