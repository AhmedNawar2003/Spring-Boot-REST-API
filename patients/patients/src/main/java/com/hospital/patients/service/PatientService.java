package com.hospital.patients.service;

import com.hospital.patients.model.Patient;
import com.hospital.patients.model.PatientModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientModel patientModel; // (patientModel)==>Bean

    public String printName(String name){
        return name.toUpperCase();
    }

    public Patient print_name(String name, Integer age) {
        return patientModel.getPatients()
                .stream()
                .filter(i -> i.getName().equals(name) || i.getAge() == age)
                .findAny()
                .orElse(new Patient());
    }
//    public List<Patient> getPatients(){
//        ArrayList<Patient> list = new ArrayList<>();
//        patientModel
//                .getName()
//                .forEach(name -> list.add(new Patient(name)));
//        return list;
//    }
}
