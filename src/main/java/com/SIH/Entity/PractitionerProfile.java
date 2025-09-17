package com.SIH.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "practitioner_profiles")
public class PractitionerProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String qualifications;
    private String specialization;
    @Column(columnDefinition = "text")
    private String availabilityJson; // e.g. JSON schedule
    @Column(columnDefinition = "text")
    private String bio;

    // getters & setters
}
