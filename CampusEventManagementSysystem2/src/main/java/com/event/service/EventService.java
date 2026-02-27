package com.event.service;

import java.util.List;

import com.event.entity.Event;

public interface EventService {
	void saveEvent(Event event);
	List<Event> getAllEvents(); 
	Event getEventById(Long id);
	void deleteEvent(Long id);

}
