package com.project.appointmentbooking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name ="patients")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name ="first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column (name ="age")
    private Integer age;
    @Column (name = "sex ")
    private String sex;
    @Column (name = "blood_group")
    private String bloodGroup;
    @Column(name = "phone")
    private String phone;
    @Column(name = "email")
    private String email;


    }


