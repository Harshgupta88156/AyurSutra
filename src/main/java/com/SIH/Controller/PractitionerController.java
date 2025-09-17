package com.SIH.Controller;

import com.SIH.Dto.CreatePractitionerDto;
import com.SIH.Dto.UpdatePractitionerDto;
import com.SIH.Entity.PractitionerProfile;
import com.SIH.Entity.User;
import com.SIH.Service.PractitionerService;
import com.SIH.Service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/practitioner")
public class PractitionerController {

    private final PractitionerService practitionerService;
    private final UserService userService;

    public PractitionerController(PractitionerService practitionerService, UserService userService){
        this.practitionerService = practitionerService;
        this.userService = userService;
    }

    @PostMapping("/profile")
    @PreAuthorize("hasRole('PRACTITIONER') or hasRole('ADMIN')")
    public PractitionerProfile createOrUpdate(Authentication authentication,
                                              @RequestBody CreatePractitionerDto dto) {
        // Get current username from JWT Authentication
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        return practitionerService.createOrUpdateProfile(user, dto);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PRACTITIONER')")
    public PractitionerProfile me(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        return practitionerService.getProfileByUser(user);
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('PRACTITIONER')")
    public PractitionerProfile update(Authentication authentication,
                                      @RequestBody UpdatePractitionerDto dto) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        return practitionerService.updateProfile(user, dto);
    }
}
