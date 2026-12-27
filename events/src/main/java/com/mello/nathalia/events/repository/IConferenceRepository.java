package com.mello.nathalia.events.repository;

import com.mello.nathalia.events.model.Conference;
import org.springframework.data.repository.ListCrudRepository;

public interface IConferenceRepository extends ListCrudRepository<Conference, Integer> {
}
