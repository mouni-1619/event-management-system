package org.tp.organizer_service.dao;

import org.springframework.stereotype.Repository;
import org.tp.organizer_service.entity.Organizer;
@Repository
public interface OrganizerDao {
   Organizer SaveOrganizear(Organizer organizer);

}
