package com.trainibit.mso_ts_validaciones_v1.controller;

import com.trainibit.mso_ts_validaciones_v1.dto.request.BuyInsuranceRequest;
import com.trainibit.mso_ts_validaciones_v1.dto.response.BuyInsuranceResponse;
import com.trainibit.mso_ts_validaciones_v1.error.InvalidRulesToBuyException;
import com.trainibit.mso_ts_validaciones_v1.service.BuyInsuranceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/buy-insurance")
public class BuyInsuranceController {

    @Autowired
    private BuyInsuranceService buyInsuranceService;

    @PostMapping()
    public ResponseEntity<BuyInsuranceResponse> buyInsurance(@Valid @RequestBody BuyInsuranceRequest buyInsuranceRequest) throws InvalidRulesToBuyException {
        return ResponseEntity.ok(buyInsuranceService.buyInsurance(buyInsuranceRequest));
    }
}
