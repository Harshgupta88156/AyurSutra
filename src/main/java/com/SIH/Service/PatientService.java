package com.SIH.Service;


import com.SIH.Dto.CreatePatientDto;
import com.SIH.Entity.PatientProfile;
import com.SIH.Entity.User;




public interface PatientService {
    PatientProfile createOrUpdateProfile(User user, CreatePatientDto dto);
    PatientProfile getProfileByUser(User user);
}
