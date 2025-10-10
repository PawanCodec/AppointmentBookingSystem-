package com.project.appointmentbooking.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.time.LocalTime;
@NoArgsConstructor
@Table(name ="appointments")
@Entity
@AllArgsConstructor
@Getter @Setter @Builder
public class Appointment {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@Enumerated(EnumType.STRING)
private AppointmentStatus status = AppointmentStatus.BOOKED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    private LocalDate date;
    private LocalTime time;

    public enum AppointmentStatus {
        BOOKED,
        CANCELLED,
        COMPLETED
    }
}
