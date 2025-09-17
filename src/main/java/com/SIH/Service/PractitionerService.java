package com.SIH.Service;

import com.SIH.Entity.PractitionerProfile;
import com.SIH.Entity.User;



public interface PractitionerService {
    PractitionerProfile createOrUpdateProfile(User user, com.SIH.Dto.CreatePractitionerDto dto);
    PractitionerProfile getProfileByUser(User user);
    PractitionerProfile updateProfile(User user, com.SIH.Dto.UpdatePractitionerDto dto);
}