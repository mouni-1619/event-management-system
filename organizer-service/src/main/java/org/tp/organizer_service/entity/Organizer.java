package org.tp.organizer_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.tp.organizer_service.entity.enums.OrganizerStatus;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organizer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;   // reference to user in auth-service

    private String name;

    @Enumerated(EnumType.STRING)
    private OrganizerStatus kycStatus;

    private String gstNumber;

    private String kycDocument; // file path or storage reference

    private Double rating;

}
