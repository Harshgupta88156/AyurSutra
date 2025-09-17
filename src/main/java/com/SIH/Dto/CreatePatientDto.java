package com.SIH.Dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreatePatientDto {
    public LocalDate dob;
    public String medicalNotes;
    public String contraindications;
    // getters/setters
}
