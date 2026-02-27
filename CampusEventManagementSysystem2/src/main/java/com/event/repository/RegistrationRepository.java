package com.event.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.entity.Event;
import com.event.entity.Registration;


public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByEvent(Event event);
}
