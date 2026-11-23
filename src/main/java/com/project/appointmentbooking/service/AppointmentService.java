package com.project.appointmentbooking.service;

import com.project.appointmentbooking.dto.AppointmentDto;

import java.util.List;

public interface AppointmentService {
    AppointmentDto bookAppointment(AppointmentDto dto);

    AppointmentDto getAppointmentById(Long id);

    List<AppointmentDto> getAppointmentsByDoctorId(Long doctorId);

    List<AppointmentDto> getAppointmentsByPatientId(Long patientId);

    void cancelAppointment(Long id, Long patientId);
}
