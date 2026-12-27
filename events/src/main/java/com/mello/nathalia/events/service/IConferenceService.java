package com.mello.nathalia.events.service;

import com.mello.nathalia.events.model.Conference;

import java.util.List;

public interface IConferenceService {

    public Conference addConference(Conference conference);
    public Conference getConferenceById(Integer id);
    public List<Conference> getAllConferences();
}
