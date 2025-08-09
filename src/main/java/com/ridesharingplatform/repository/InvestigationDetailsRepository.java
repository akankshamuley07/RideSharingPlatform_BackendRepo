package com.ridesharingplatform.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.ridesharingplatform.model.InvestigationDetails;

@Repository
public interface InvestigationDetailsRepository extends JpaRepository<InvestigationDetails, Integer>{

	 @Query("SELECT i FROM InvestigationDetails i WHERE i.incident.incidentId = :incidentId")
	  public Optional<InvestigationDetails> findInvestigationDetailsByIncidentId(@Param("incidentId") String incidentId);
}
