package com.project.appointmentbooking.repositories;

import com.project.appointmentbooking.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository <Appointment, Long> {
    List<Appointment>findByDoctorId(Long doctorId);
    List<Appointment>findByPatientId(Long patientId);
    boolean existsByDoctorIdAndDateAndTimeAndStatus(
            Long doctorId, LocalDate date, LocalTime time, Appointment.AppointmentStatus status);
    boolean existsByDoctorIdAndDateAndStatus(
            Long doctorId, LocalDate date, Appointment.AppointmentStatus status);
    boolean existsByPatientIdAndDateAndTimeAndStatus(
            Long patientId, LocalDate date, LocalTime time, Appointment.AppointmentStatus status);
}
