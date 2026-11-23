package com.project.appointmentbooking.implementation;

import com.project.appointmentbooking.dto.PatientDto;
import com.project.appointmentbooking.entity.Patient;
import com.project.appointmentbooking.repositories.PatientRepository;
import com.project.appointmentbooking.service.PatientService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    private Patient mapToEntity(PatientDto dto) {
        return Patient.builder()

                .firstName(dto.getFirstName())
                .age(dto.getAge())
                .sex(dto.getSex())
                .bloodGroup(dto.getBloodGroup())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .build();
    }

    private PatientDto mapToDto(Patient patient) {
        return PatientDto.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .age(patient.getAge())
                .sex(patient.getSex())
                .bloodGroup(patient.getBloodGroup())
                .phone(patient.getPhone())
                .email(patient.getEmail())
                .build();
    }

    @Override
    public PatientDto create(PatientDto dto) {
        Patient saved = patientRepository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    @Override
    public PatientDto get(Long id) {
        return patientRepository.findById(id)
                .map(this::mapToDto)
                .orElse(null);
    }

    @Override
    public List<PatientDto> getAll() {
        return patientRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PatientDto update(Long id, PatientDto dto) {
        return patientRepository.findById(id)
                .map(existing -> {
                    existing.setFirstName(dto.getFirstName());
                    existing.setAge(dto.getAge());
                    existing.setSex(dto.getSex());
                    existing.setBloodGroup(dto.getBloodGroup());
                    existing.setPhone(dto.getPhone());
                    existing.setEmail(dto.getEmail());
                    return mapToDto(patientRepository.save(existing));
                }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}
