package com.hospital.patients.controller;

import com.hospital.patients.model.Inc;
import com.hospital.patients.model.Patient;
import com.hospital.patients.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService; //(patientService==> Bean)


    @GetMapping("/print-name")
    public void printPatientName(){
        System.out.println("My Name:::::");
    }
    @GetMapping("/print-name-str")
    public String printPatientNameStr(){
       return patientService.printName("Ahmed Nawar");
    }
    @GetMapping("/printName")
    public ResponseEntity returnPatientName(@RequestParam String name,
                                            @RequestParam("a")Integer age){
       return ResponseEntity.ok(patientService.print_name(name,age));
    }
//    @GetMapping("/getPatients")
//    public ResponseEntity getPatients(){
//        return ResponseEntity.ok(patientService.getPatients());
//    }
    @PostMapping("/savePatient")
    public ResponseEntity savePatients(@RequestBody Patient patient){
        return ResponseEntity.ok(patient);
    }

}
