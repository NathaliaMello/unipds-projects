package com.mello.nathalia.events.service;

import com.mello.nathalia.events.model.Session;

import java.util.List;

public interface ISessionService {

    public Session addSession(Session session);
    public Session findById(Integer id);
    public List<Session> findAll();
}
