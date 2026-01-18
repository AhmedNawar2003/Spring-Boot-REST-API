package com.hospital.patients.model;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Inc {
    private UUID id;
    private String patientName;
    private  Integer IncNo;
}
