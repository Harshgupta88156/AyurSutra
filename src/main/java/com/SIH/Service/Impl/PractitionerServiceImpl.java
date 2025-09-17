package com.SIH.Service.Impl;
import com.SIH.Dto.CreatePractitionerDto;
import com.SIH.Dto.UpdatePractitionerDto;
import com.SIH.Entity.PractitionerProfile;
import com.SIH.Entity.User;
import com.SIH.GlobalException.ResourceNotFoundException;
import com.SIH.Repository.PractitionerProfileRepository;
import com.SIH.Service.PractitionerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PractitionerServiceImpl implements PractitionerService {
    private final PractitionerProfileRepository repo;

    public PractitionerServiceImpl(PractitionerProfileRepository repo) { this.repo = repo; }

    @Override
    @Transactional
    public PractitionerProfile createOrUpdateProfile(User user, CreatePractitionerDto dto) {
        return repo.findByUserId(user.getId())
                .map(p -> {
                    p.setQualifications(dto.qualifications);
                    p.setSpecialization(dto.specialization);
                    p.setAvailabilityJson(dto.availabilityJson);
                    p.setBio(dto.bio);
                    return repo.save(p);
                })
                .orElseGet(() -> {
                    PractitionerProfile p = new PractitionerProfile();
                    p.setUser(user);
                    p.setQualifications(dto.qualifications);
                    p.setSpecialization(dto.specialization);
                    p.setAvailabilityJson(dto.availabilityJson);
                    p.setBio(dto.bio);
                    return repo.save(p);
                });
    }

    @Override
    public PractitionerProfile getProfileByUser(User user) {
        return repo.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Practitioner profile not found for user: " + user.getId()));
    }

    @Override
    @Transactional
    public PractitionerProfile updateProfile(User user, UpdatePractitionerDto dto) {
        PractitionerProfile p = repo.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Practitioner profile not found"));
        p.setQualifications(dto.qualifications);
        p.setSpecialization(dto.specialization);
        p.setAvailabilityJson(dto.availabilityJson);
        p.setBio(dto.bio);
        return repo.save(p);
    }
}

