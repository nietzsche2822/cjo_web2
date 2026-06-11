package com.ifsp.cjo_web2.domain.service;

import com.ifsp.cjo_web2.domain.EventRequestDTO;
import com.ifsp.cjo_web2.domain.event.Event;
import com.ifsp.cjo_web2.repositories.EventRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    private static final String DEFAULT_IMAGE =
            "https://placehold.co/600x400/png";

    public Event create_event(EventRequestDTO data) {

        String imgurl = DEFAULT_IMAGE;

        Event newEvent = new Event();

        newEvent.setTitle(data.title());
        newEvent.setDescription(data.description());
        newEvent.setDate(data.date());
        newEvent.setCity(data.city());
        newEvent.setState(data.state());
        newEvent.setRemote(data.remote());
        newEvent.setEventUrl(data.eventurl());
        newEvent.setImgUrl(imgurl);

        return eventRepository.save(newEvent);
    }

    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    public Event findById(UUID id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public Event update(UUID id, EventRequestDTO data) {

        Event event = findById(id);

        event.setTitle(data.title());
        event.setDescription(data.description());
        event.setDate(data.date());
        event.setCity(data.city());
        event.setState(data.state());
        event.setRemote(data.remote());
        event.setEventUrl(data.eventurl());

        return eventRepository.save(event);
    }

    public void delete(UUID id) {

        Event event = findById(id);

        eventRepository.delete(event);
    }
}