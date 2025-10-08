package com.pm.patientservice.controller;

import com.pm.patientservice.dto.CreateValidateGroup;
import com.pm.patientservice.dto.RequestPatientDTO;
import com.pm.patientservice.dto.ResponsePatientDTO;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import com.pm.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;



import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@Tag(name="Patient", description = "API for managing Patients")
public class PatientController {

    private final PatientService patientService;

    @Autowired
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    @Operation(summary = "Get Patients")
    public ResponseEntity<List<ResponsePatientDTO>> getAllPatients() {

        return ResponseEntity.ok().body(patientService.findAll());
    }

    @PostMapping
    @Operation(summary = "Crete new  Patient")
    public ResponseEntity<ResponsePatientDTO> savePatient(@Validated({Default.class,CreateValidateGroup.class})  @RequestBody RequestPatientDTO requestPatientDTO) {
        return ResponseEntity.ok().body(patientService.savePatient(requestPatientDTO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a Patient")
    public ResponseEntity<ResponsePatientDTO> updatePatient( @PathVariable UUID id,  @RequestBody RequestPatientDTO requestPatientDTO) {
        return ResponseEntity.ok().body(patientService.updatePatient(id,requestPatientDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Patient")
    public ResponseEntity<String> deletePatient(@PathVariable UUID id) {
        String s=patientService.deletePatient(id);
        return ResponseEntity.ok().body(s);
    }


}
