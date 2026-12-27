package com.mello.nathalia.events.service.impl;

import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.model.Subscription;
import com.mello.nathalia.events.model.User;
import com.mello.nathalia.events.repository.ISubscriptionRepository;
import com.mello.nathalia.events.service.ISubscriptionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SubscriptionServiceImpl implements ISubscriptionService {

    private final ISubscriptionRepository repository;

    public SubscriptionServiceImpl(ISubscriptionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Subscription subscribe(Subscription subscription) {
        subscription.setCreatedAt(LocalDateTime.now());
        subscription.setUniqueId(UUID.randomUUID().toString());
        return repository.save(subscription);
    }

    @Override
    public List<Subscription> getAllByUser(User user) {
        return repository.findById_User(user);
    }

    @Override
    public List<Subscription> getAllBySession(Session session) {
        return repository.findById_Session(session);
    }
}
