package com.hospital.patients.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @JsonProperty("firstname")
    private String name;
    private int age;
}
