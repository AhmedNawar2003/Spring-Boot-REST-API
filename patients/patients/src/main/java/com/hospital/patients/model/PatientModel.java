package com.hospital.patients.model;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PatientModel {
    @Getter
    List<Patient> patients = new ArrayList<>();
     PatientModel(){
         patients.add(new Patient("ahmed",20));
         patients.add(new Patient("ali",22));
         patients.add(new Patient("Mohamed",30));
         patients.add(new Patient("Khaled",40));
         patients.add(new Patient("Menna",22));

    }


}
