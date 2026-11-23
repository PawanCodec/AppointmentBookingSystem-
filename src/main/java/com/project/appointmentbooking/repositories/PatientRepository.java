package com.project.appointmentbooking.repositories;

import com.project.appointmentbooking.entity.Patient;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select patient from Patient patient where patient.id = :id")
    Optional<Patient> findByIdForUpdate(@Param("id") Long id);

    Optional<Patient> findByEmail(String email);

    List<Patient> findByFirstNameIgnoreCase(String firstName);
    List<Patient>findByLastNameIgnoreCase(String lastName);

    long countByBloodGroup(String bloodGroup);

}
