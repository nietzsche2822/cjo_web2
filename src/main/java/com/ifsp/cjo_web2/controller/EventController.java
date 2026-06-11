package com.ifsp.cjo_web2.controller;

import com.ifsp.cjo_web2.domain.EventRequestDTO;
import com.ifsp.cjo_web2.domain.event.Event;
import com.ifsp.cjo_web2.domain.service.EventService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/event")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Event> create(

            @RequestParam("title") String title,

            @RequestParam(value = "description", required = false)
            String description,

            @RequestParam("city") String city,

            @RequestParam("state") String state,

            @RequestParam("date")
            @DateTimeFormat(pattern = "yyyy-MM-dd")
            Date date,

            @RequestParam("remote") Boolean remote,

            @RequestParam("eventUrl") String eventUrl,

            @RequestParam(value = "image", required = false)
            MultipartFile image
    ) {

        EventRequestDTO eventRequestDTO = new EventRequestDTO(
                title,
                description,
                date,
                city,
                state,
                remote,
                eventUrl,
                image
        );

        Event newEvent = eventService.create_event(eventRequestDTO);

        return ResponseEntity.ok(newEvent);
    }

    @GetMapping
    public ResponseEntity<List<Event>> findAll() {
        List<Event> events = eventService.findAll();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> findById(@PathVariable UUID id) {
        Event event = eventService.findById(id);
        return ResponseEntity.ok(event);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> update(
            @PathVariable UUID id,
            @RequestBody EventRequestDTO eventRequestDTO) {

        Event updatedEvent = eventService.update(id, eventRequestDTO);
        return ResponseEntity.ok(updatedEvent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        eventService.delete(id);
        return ResponseEntity.noContent().build();
    }
}