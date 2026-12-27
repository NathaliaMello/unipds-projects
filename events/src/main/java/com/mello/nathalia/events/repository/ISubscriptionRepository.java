package com.mello.nathalia.events.repository;

import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.model.Subscription;
import com.mello.nathalia.events.model.SubscriptionId;
import com.mello.nathalia.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ISubscriptionRepository extends ListCrudRepository<Subscription, SubscriptionId> {

    public List<Subscription> findById_User(User user);
    public List<Subscription> findById_Session(Session session);

}
