package com.trainibit.mso_ts_validaciones_v1.service.impl;

import com.trainibit.mso_ts_validaciones_v1.dto.external.HealthInsuranceDataResponse;
import com.trainibit.mso_ts_validaciones_v1.dto.external.HealthInsuranceResponse;
import com.trainibit.mso_ts_validaciones_v1.dto.request.BuyInsuranceRequest;
import com.trainibit.mso_ts_validaciones_v1.dto.response.BuyInsuranceResponse;
import com.trainibit.mso_ts_validaciones_v1.error.InvalidRulesToBuyException;
import com.trainibit.mso_ts_validaciones_v1.service.BuyInsuranceService;
import com.trainibit.mso_ts_validaciones_v1.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyInsuranceServiceImpl implements BuyInsuranceService {

    @Autowired
    private Utils utilsService;

    @Autowired
    private HealthInsuranceService healthInsuranceService;

    @Override
    public BuyInsuranceResponse buyInsurance(BuyInsuranceRequest buyInsuranceRequest) throws InvalidRulesToBuyException {
        Integer age = utilsService.getAge(buyInsuranceRequest.getCliente().getFechaNacimiento());
        Integer gender  = buyInsuranceRequest.getCliente().getIdGenero();

        HealthInsuranceResponse insurance = healthInsuranceService.getHealthInsuranceById(buyInsuranceRequest.getIdSeguro());
        HealthInsuranceDataResponse dataInsurance = insurance.getSeguros().get(0);

        Integer minAge = dataInsurance.getRequirements().getMinAge();
        Integer maxAge = dataInsurance.getRequirements().getMaxAge();
        List<Integer> allowGenders = dataInsurance.getRequirements().getIdGenders();

        BuyInsuranceResponse response = new BuyInsuranceResponse();

        if (age >= minAge && age <= maxAge ) {
            if (allowGenders.contains(gender)) {
                response.setCodigo(201);
                response.setRespuesta("Nos complace informarle que cumple con los requisitos para acceder al seguro " + dataInsurance.getName() + " ¡Felicitaciones!");
                return response;
            }
        }

        String messageError = "Lamentamos informarle que no podemos ofrecerle el seguro " + dataInsurance.getName() + " porque no cumple con ciertos requisitos establecidos. Por favor, revise los criterios necesarios o considere otras opciones.";

        throw new InvalidRulesToBuyException(messageError);
    }
}
