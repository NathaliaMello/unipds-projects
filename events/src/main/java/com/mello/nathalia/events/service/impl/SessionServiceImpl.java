package com.mello.nathalia.events.service.impl;

import com.mello.nathalia.events.exception.NotFoundException;
import com.mello.nathalia.events.model.Session;
import com.mello.nathalia.events.repository.ISessionRepository;
import com.mello.nathalia.events.service.ISessionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionServiceImpl implements ISessionService {

    private final ISessionRepository repository;

    public SessionServiceImpl(ISessionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Session addSession(Session session) {
        return repository.save(session);
    }

    @Override
    public Session findById(Integer id) {
        return repository.findById(id).orElseThrow(
                () -> new NotFoundException("Session not found with id: " + id)
        );
    }

    @Override
    public List<Session> findAll() {
        return repository.findAll();
    }

}
