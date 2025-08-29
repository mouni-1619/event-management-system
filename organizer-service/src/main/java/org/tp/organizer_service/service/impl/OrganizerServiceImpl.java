package org.tp.organizer_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.tp.organizer_service.dao.OrganizerDao;
import org.tp.organizer_service.dto.OrganizerRequest;
import org.tp.organizer_service.dto.OrganizerResponce;
import org.tp.organizer_service.entity.Organizer;
import org.tp.organizer_service.service.OrganizerService;
@RequiredArgsConstructor
public class OrganizerServiceImpl implements OrganizerService {
    private final OrganizerDao organizerDao;
    @Override
    public OrganizerResponce Register(OrganizerRequest organizerRequest) {
        Organizer o=new Organizer();

        return null ;
    }
}
