package com.hospital.patients.controller;

import com.hospital.patients.model.Inc;
import com.hospital.patients.model.IncModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/inc")
public class IncController {
    @GetMapping("/getPatientInc")
    public Inc getPatientInc(){
//        Inc inc = new Inc();
//        inc.setId(UUID.fromString(UUID.randomUUID().toString()));
//        inc.setIncNo(2003);
//        inc.setPatientName("Ahmed");
//        return inc;

        // Best Way using Builder Design Pattern
        return Inc.builder()
                .IncNo(2000)
                .patientName("Omr")
                .id(UUID.randomUUID())
                .build();
    };
}
