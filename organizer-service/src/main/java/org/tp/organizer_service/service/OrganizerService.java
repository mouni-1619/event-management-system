package org.tp.organizer_service.service;

import org.springframework.stereotype.Service;
import org.tp.organizer_service.dto.OrganizerRequest;
import org.tp.organizer_service.dto.OrganizerResponce;
@Service
public interface OrganizerService {
    OrganizerResponce Register(OrganizerRequest organizerRequest);
}
