package com.trainibit.mso_ts_validaciones_v1.service;

import com.trainibit.mso_ts_validaciones_v1.dto.request.BuyInsuranceRequest;
import com.trainibit.mso_ts_validaciones_v1.dto.response.BuyInsuranceResponse;
import com.trainibit.mso_ts_validaciones_v1.error.InvalidRulesToBuyException;

public interface BuyInsuranceService {
    BuyInsuranceResponse buyInsurance(BuyInsuranceRequest buyInsuranceRequest) throws InvalidRulesToBuyException;
}
