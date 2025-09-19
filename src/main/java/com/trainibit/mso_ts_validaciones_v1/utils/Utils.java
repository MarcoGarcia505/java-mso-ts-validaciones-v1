package com.trainibit.mso_ts_validaciones_v1.utils;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

@Service
public class Utils {
    public Integer getAge(Date date) {
        LocalDate dateOfBirth = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(dateOfBirth, currentDate);
        int year = period.getYears();

        return year;
    }
}
