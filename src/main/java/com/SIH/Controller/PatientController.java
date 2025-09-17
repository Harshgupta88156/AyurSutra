package com.SIH.Controller;

import com.SIH.Dto.CreatePatientDto;
import com.SIH.Entity.PatientProfile;
import com.SIH.Entity.User;
import com.SIH.Service.PatientService;
import com.SIH.Service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    private final PatientService patientService;
    private final UserService userService;

    public PatientController(PatientService patientService, UserService userService){
        this.patientService = patientService;
        this.userService = userService;
    }

    @PostMapping("/profile")
    @PreAuthorize("hasRole('PATIENT') or hasRole('ADMIN')")
    public PatientProfile createOrUpdate(Authentication authentication,
                                         @RequestBody CreatePatientDto dto) {
        // get current logged-in username from JWT
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow();
        return patientService.createOrUpdateProfile(user, dto);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    public PatientProfile me(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow();
        return patientService.getProfileByUser(user);
    }
}
