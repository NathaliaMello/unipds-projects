package com.mello.nathalia.events.service;

import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.model.Subscription;
import com.mello.nathalia.events.model.User;

import java.util.List;

public interface ISubscriptionService {

    public Subscription subscribe(Subscription subscription);
    public List<Subscription> getAllByUser(User user);
    public List<Subscription> getAllBySession(Session session);
}
