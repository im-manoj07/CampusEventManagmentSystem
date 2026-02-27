package com.event.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.event.entity.Event;
import com.event.entity.Registration;
import com.event.repository.RegistrationRepository;
 

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationRepository repo;

    @Override
    public void saveRegistration(Registration registration) {
        repo.save(registration);
    }

    @Override
    public List<Registration> getRegistrationsByEvent(Event event) {
        return repo.findByEvent(event);
    }
}
