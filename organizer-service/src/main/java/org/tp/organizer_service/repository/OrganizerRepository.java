package org.tp.organizer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tp.organizer_service.entity.Organizer;

public interface OrganizerRepository extends JpaRepository<Organizer,Long> {
}
