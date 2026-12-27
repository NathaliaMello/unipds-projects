package com.mello.nathalia.events.controller;

import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.service.ISessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")
public class SessionController {

    private final ISessionService service;

    public SessionController(ISessionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Session> addSession(@RequestBody Session session) {
        return ResponseEntity.ok(service.addSession(session));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Session> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }


    @GetMapping
    public ResponseEntity<List<Session>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
