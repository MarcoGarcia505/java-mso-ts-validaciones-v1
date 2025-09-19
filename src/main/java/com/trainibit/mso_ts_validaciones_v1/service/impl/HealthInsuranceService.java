package com.trainibit.mso_ts_validaciones_v1.service.impl;


import com.trainibit.mso_ts_validaciones_v1.client.HealthInsuranceClient;
import com.trainibit.mso_ts_validaciones_v1.dto.external.HealthInsuranceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HealthInsuranceService {

    @Autowired
    private HealthInsuranceClient healthInsuranceClient;

    public HealthInsuranceResponse getAllHealthInsurance() {
        return healthInsuranceClient.getAllHealthInsurance();
    }

    public HealthInsuranceResponse getHealthInsuranceById(Integer idHealthInsurance) {
        return healthInsuranceClient.getHealthInsuranceById(idHealthInsurance);
    }
}
