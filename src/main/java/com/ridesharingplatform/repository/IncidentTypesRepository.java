package com.ridesharingplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridesharingplatform.model.IncidentTypes;

@Repository
public interface IncidentTypesRepository extends JpaRepository<IncidentTypes, Integer>{

}
