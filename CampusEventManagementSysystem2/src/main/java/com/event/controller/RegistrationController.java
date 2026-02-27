package com.event.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.event.entity.Event;
import com.event.entity.Registration;
import com.event.service.EventService;
import com.event.service.RegistrationService;

 
@Controller
public class RegistrationController {

    @Autowired
    private RegistrationService regService;

    @Autowired
    private EventService eventService;

    @GetMapping("/registerEvent")
    public String registerForm(@RequestParam Long eventId, Model model) {
        Registration reg = new Registration();
        Event event = eventService.getEventById(eventId);

        reg.setEvent(event);
        model.addAttribute("registration", reg);

        return "register_event";
    }

    @PostMapping("/saveRegistration")
    public String saveRegistration(@ModelAttribute Registration registration) {
        regService.saveRegistration(registration);
        return "registration_success";
    }

    @GetMapping("/viewRegistrations")
    public String viewRegistrations(@RequestParam Long eventId, Model model) {
        Event event = eventService.getEventById(eventId);
        model.addAttribute("registrations",
                regService.getRegistrationsByEvent(event));
        return "registration_list";
    }
}
