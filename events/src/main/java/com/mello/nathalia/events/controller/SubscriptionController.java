package com.mello.nathalia.events.controller;

import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.model.Subscription;
import com.mello.nathalia.events.model.User;
import com.mello.nathalia.events.service.ISubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private ISubscriptionService service;

    public SubscriptionController(ISubscriptionService service) {
        this.service = service;
    }

    @PostMapping()
    public ResponseEntity<Subscription> subscribe(@RequestBody Subscription subscription) {
        return ResponseEntity.status(201).body(service.subscribe(subscription));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Subscription>> getSubscriptionsByUserId(@PathVariable Integer userId) {
        User user = new User();
        user.setUserId(userId);
        return ResponseEntity.ok(service.getAllByUser(user));
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<Subscription>> getSubscriptionsBySessionId(@PathVariable Integer sessionId) {
        Session session = new Session();
        session.setIdSession(sessionId);
        return ResponseEntity.ok(service.getAllBySession(session));
    }

}
