package com.mello.nathalia.events.repository;

import com.mello.nathalia.events.model.Session;
import org.springframework.data.repository.ListCrudRepository;

public interface ISessionRepository extends ListCrudRepository<Session, Integer> {
}
