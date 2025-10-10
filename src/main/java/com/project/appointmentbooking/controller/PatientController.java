package com.project.appointmentbooking.controller;

import com.project.appointmentbooking.dto.PatientDto;
import com.project.appointmentbooking.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;


    }


    // ---------- CREATE ----------
    @PostMapping
    public ResponseEntity<PatientDto> create(@RequestBody PatientDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientService.create(dto));
    }

    // ---------- READ ONE ----------
    @GetMapping("/{id}")
    public PatientDto get(@PathVariable Long id) {
        return patientService.get(id);
    }

    // ---------- READ ALL ----------
    @GetMapping
    public List<PatientDto> getAll() {
        return patientService.getAll();
    }

    // ---------- UPDATE ----------
    @PutMapping("/{id}")
    public PatientDto update(@PathVariable Long id,
                             @RequestBody PatientDto dto) {
        return patientService.update(id, dto);
    }

    // ---------- DELETE ----------
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        patientService.delete(id);
    }


}
