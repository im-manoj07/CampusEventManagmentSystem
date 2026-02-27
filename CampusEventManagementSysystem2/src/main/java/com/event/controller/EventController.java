package com.event.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.event.entity.Event;
import com.event.service.EventService;

@Controller
public class EventController {
	@Autowired
	private EventService service;	
	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/addEvent")
    public String addEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "add_event";
    }
	
	@PostMapping("/saveEvent")
    public String saveEvent(@ModelAttribute Event event) {
        service.saveEvent(event);
        return "redirect:/events";
    }
	
	@GetMapping("/events")
    public String viewEvents(Model model) {
        model.addAttribute("events", service.getAllEvents());
        return "event_list";
    }
	
	@GetMapping("/eventDetails")
	public String eventDetails(@RequestParam Long id, Model model) {
	    model.addAttribute("event", service.getEventById(id));
	    return "event_details";
	}

	
	@GetMapping("/editEvent")
	public String editEvent(@RequestParam Long id, Model model) {
	    model.addAttribute("event", service.getEventById(id));
	    return "add_event";
	}
	
	@GetMapping("/deleteEvent")
	public String deleteEvent(@RequestParam Long id) {
	    service.deleteEvent(id);
	    return "redirect:/events";
	}


	
	
}
