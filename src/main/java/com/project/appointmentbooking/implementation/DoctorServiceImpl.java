package com.project.appointmentbooking.implementation;

import com.project.appointmentbooking.dto.DoctorDto;
import com.project.appointmentbooking.entity.Doctor;
import com.project.appointmentbooking.repositories.DoctorRepository;
import com.project.appointmentbooking.service.DoctorService;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Builder

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository;

    public DoctorServiceImpl(DoctorRepository repository) {
        this.repository = repository;
    }

    private DoctorDto mapToDto(Doctor doctor) {
        return DoctorDto.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .email(doctor.getEmail())
                .build();
    }

    private Doctor mapToEntity(DoctorDto dto) {
        return Doctor.builder()
                .id(dto.getId())
                .name(dto.getName())
                .specialization(dto.getSpecialization())
                .email(dto.getEmail())
                .build();
    }

    @Override
    public DoctorDto create(DoctorDto dto) {
        Doctor saved = repository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    @Override
    public List<DoctorDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorDto getById(Long id) {
        return repository.findById(id)
                .map(this::mapToDto)
                .orElse(null);
    }

    @Override
    public DoctorDto update(Long id, DoctorDto dto) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(dto.getName());
                    existing.setSpecialization(dto.getSpecialization());
                    existing.setEmail(dto.getEmail());
                    return mapToDto(repository.save(existing));
                }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
