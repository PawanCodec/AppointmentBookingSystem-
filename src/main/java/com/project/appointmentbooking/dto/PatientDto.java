package com.project.appointmentbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {
    private Long id;

    private String firstName;
    private Integer age;
    private String sex;
    private String bloodGroup;
    private String phone;
    private String email;

}

