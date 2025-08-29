package org.tp.organizer_service.dao.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.tp.organizer_service.dao.OrganizerDao;
import org.tp.organizer_service.entity.Organizer;
import org.tp.organizer_service.repository.OrganizerRepository;


@RequiredArgsConstructor
public class OrganizerDaoImpl implements OrganizerDao {
    private final OrganizerRepository organizerRepository;
    @Override
    public Organizer SaveOrganizear(Organizer organizer) {
        return organizerRepository.save(organizer);
    }

}
