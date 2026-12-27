package com.mello.nathalia.events.service.impl;

import com.mello.nathalia.events.exception.NotFoundException;
import com.mello.nathalia.events.model.Conference;
import com.mello.nathalia.events.repository.IConferenceRepository;
import com.mello.nathalia.events.service.IConferenceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements IConferenceService {

    private final IConferenceRepository repository;

    public ConferenceServiceImpl(IConferenceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Conference addConference(Conference conference) {
       return repository.save(conference);
    }

    @Override
    public Conference getConferenceById(Integer id) {
        return repository.findById(id).orElseThrow(
                () -> new NotFoundException("Conference " + id + " not found"));
    }

    @Override
    public List<Conference> getAllConferences() {
        return repository.findAll();
    }
}
