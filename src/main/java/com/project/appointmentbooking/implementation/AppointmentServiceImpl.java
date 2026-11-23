package com.project.appointmentbooking.implementation;

import com.project.appointmentbooking.dto.AppointmentDto;
import com.project.appointmentbooking.entity.Appointment;
import com.project.appointmentbooking.entity.Doctor;
import com.project.appointmentbooking.entity.Patient;
import com.project.appointmentbooking.mapper.AppointmentMapper; // Assuming this exists
import com.project.appointmentbooking.repositories.AppointmentRepository;
import com.project.appointmentbooking.repositories.DoctorRepository;
import com.project.appointmentbooking.repositories.PatientRepository;
import com.project.appointmentbooking.service.AppointmentService;
import com.project.appointmentbooking.service.DoctorAvailabilityService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DoctorAvailabilityService doctorAvailabilityService;

    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            PatientRepository patientRepository,
            DoctorAvailabilityService doctorAvailabilityService) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.doctorAvailabilityService = doctorAvailabilityService;
    }

    @Override
    @Transactional
    public AppointmentDto bookAppointment(AppointmentDto dto) {
        if (dto == null || dto.getDoctorId() == null || dto.getPatientId() == null
                || dto.getDate() == null || dto.getTime() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Doctor, patient, date, and time are required");
        }

        Doctor doctor = doctorRepository.findByIdForUpdate(dto.getDoctorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
        Patient patient = patientRepository.findByIdForUpdate(dto.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));

        boolean slotAvailable = doctorAvailabilityService
                .getAvailableSlots(doctor.getId(), dto.getDate()).contains(dto.getTime());
        if (!slotAvailable) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "The selected time is not available for this doctor");
        }
        if (appointmentRepository.existsByPatientIdAndDateAndTimeAndStatus(
                patient.getId(), dto.getDate(), dto.getTime(), Appointment.AppointmentStatus.BOOKED)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "The patient already has an appointment at that date and time");
        }

        Appointment appointment = AppointmentMapper.toEntity(dto, doctor, patient);
        return AppointmentMapper.toDto(appointmentRepository.save(appointment));
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
        return AppointmentMapper.toDto(appointment);
    }

    @Override
    public List<AppointmentDto> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(AppointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(AppointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void cancelAppointment(Long id, Long patientId) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
        if (patientId == null || appointment.getPatient().getId() != patientId) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }
        if (appointment.getStatus() != Appointment.AppointmentStatus.BOOKED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Appointment is not active");
        }
        appointment.setStatus(Appointment.AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }
}
