package com.SIH.Service.Impl;

import com.SIH.Dto.CreatePatientDto;
import com.SIH.Entity.PatientProfile;
import com.SIH.Entity.User;
import com.SIH.GlobalException.ResourceNotFoundException;
import com.SIH.Repository.PatientProfileRepository;
import com.SIH.Service.PatientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientServiceImpl implements PatientService {
    private final PatientProfileRepository repo;

    public PatientServiceImpl(PatientProfileRepository repo) { this.repo = repo; }

    @Override
    @Transactional
    public PatientProfile createOrUpdateProfile(User user, CreatePatientDto dto) {
        return repo.findByUserId(user.getId())
                .map(p -> {
                    p.setDob(dto.dob);
                    p.setMedicalNotes(dto.medicalNotes);
                    p.setContraindications(dto.contraindications);
                    return repo.save(p);
                })
                .orElseGet(() -> {
                    PatientProfile p = new PatientProfile();
                    p.setUser(user);
                    p.setDob(dto.dob);
                    p.setMedicalNotes(dto.medicalNotes);
                    p.setContraindications(dto.contraindications);
                    return repo.save(p);
                });
    }

    @Override
    public PatientProfile getProfileByUser(User user) {
        return repo.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient profile not found for user: " + user.getId()));
    }
}

