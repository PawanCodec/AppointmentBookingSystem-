package com.project.appointmentbooking.service;

import com.project.appointmentbooking.dto.PatientDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface PatientService {
    PatientDto create(PatientDto dto);
    PatientDto get(Long id);
    List<PatientDto> getAll();
    PatientDto update(Long id, PatientDto dto);
    void delete(Long id);
}
