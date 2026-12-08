package com.mvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mvc.model.Donor;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Integer> {

	public Optional<Donor> findByEmailAndPassword(String email, String password);
		
	public Optional<Donor> findByEmail(String email);
	
	 @Query("SELECT d FROM Donor d WHERE " +
	           "(:bloodGroup IS NULL OR d.bloodGroup = :bloodGroup) AND " +
	           "(:city IS NULL OR LOWER(d.city) = LOWER(:city))")
	    List<Donor> searchDonors(
	            @Param("bloodGroup") String bloodGroup,
	            @Param("city") String city);

}
