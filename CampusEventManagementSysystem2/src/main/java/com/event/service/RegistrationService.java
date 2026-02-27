package com.event.service;


import java.util.List;

import com.event.entity.Event;
import com.event.entity.Registration;

public interface RegistrationService {
    void saveRegistration(Registration registration);
    List<Registration> getRegistrationsByEvent(Event event);
}
