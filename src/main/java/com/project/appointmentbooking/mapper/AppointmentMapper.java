package com.project.appointmentbooking.mapper;

import com.project.appointmentbooking.dto.AppointmentDto;
import com.project.appointmentbooking.entity.Appointment;
import com.project.appointmentbooking.entity.Doctor;
import com.project.appointmentbooking.entity.Patient;

public class AppointmentMapper {

    public static Appointment toEntity(AppointmentDto dto, Doctor doctor, Patient patient) {
        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setDate(dto.getDate());
        appointment.setTime(dto.getTime());
        appointment.setStatus(Appointment.AppointmentStatus.BOOKED); // or use AppointmentStatus.valueOf(dto.getStatus())
        return appointment;
    }

    public static AppointmentDto toDto(Appointment appointment) {
        AppointmentDto dto = new AppointmentDto();
        dto.setId(appointment.getId());
        dto.setDoctorId(appointment.getDoctor().getId());
        dto.setPatientId(appointment.getPatient().getId());
        dto.setDate(appointment.getDate());
        dto.setTime(appointment.getTime());
        dto.setStatus(appointment.getStatus().name()); // Convert enum to String
        return dto;
    }
}
