package com.project.appointmentbooking.service;

import com.project.appointmentbooking.dto.DoctorDto;

import java.util.List;

public interface DoctorService {

    DoctorDto create(DoctorDto dto);
    List<DoctorDto> getAll();
    DoctorDto getById(Long id);
    DoctorDto update(Long id, DoctorDto dto);
    void delete(Long id);
}
