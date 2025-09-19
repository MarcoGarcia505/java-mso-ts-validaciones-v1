package com.trainibit.mso_ts_validaciones_v1.client;


import com.trainibit.mso_ts_validaciones_v1.dto.external.HealthInsuranceResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="healthInsurance", url = "${mso.es.consulta.seguros.v1.url}")
public interface HealthInsuranceClient {
    @GetMapping("/seguros")
    HealthInsuranceResponse getAllHealthInsurance();

    @GetMapping("/seguros/{idHealthInsurance}")
    HealthInsuranceResponse getHealthInsuranceById(@PathVariable Integer idHealthInsurance);
}
