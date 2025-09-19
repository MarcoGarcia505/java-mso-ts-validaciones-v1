package com.trainibit.mso_ts_validaciones_v1.dto.external;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class HealthInsuranceDataResponse {
    private Integer id;
    private String name;
    private String description;
    private List<String> benefits;
    private Integer cost;
    private RequirementsHealthInsuranceResponse requirements;

    public HealthInsuranceDataResponse(Integer id, String name, String description, List<String> benefits, Integer cost, RequirementsHealthInsuranceResponse requirements) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.benefits = benefits;
        this.cost = cost;
        this.requirements = requirements;
    }
}
