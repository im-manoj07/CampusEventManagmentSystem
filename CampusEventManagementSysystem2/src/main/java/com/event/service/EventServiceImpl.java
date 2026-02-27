package com.event.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.event.entity.Event;
import com.event.repository.EventRepository;

@Service
public class EventServiceImpl implements EventService {
	
	@Autowired
	private EventRepository eventRepo;
	
	@Override
	public List<Event> getAllEvents() {
		 System.out.println("EventServiceImpl.getAllEvents()");
		return  eventRepo.findAll();
	}	
	@Override
	public void saveEvent(Event event) {
		System.out.println("EventServiceImpl.saveEvent()");
		
		
		if(event != null)
			eventRepo.save(event);
	}
	
	@Override
	public Event getEventById(Long id) {
	    return eventRepo.findById(id).orElse(null);
	}

	@Override
	public void deleteEvent(Long id) {
	    eventRepo.deleteById(id);
	}


}
