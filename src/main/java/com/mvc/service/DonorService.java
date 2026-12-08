package com.mvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mvc.dao.DonorRepository;
import com.mvc.model.Donor;

@Service
public class DonorService {
	DonorRepository repository;
	
	public DonorService(DonorRepository repository) {
		super();
		this.repository = repository;
	}

	public Donor saveDonor(Donor donor) {
		return repository.save(donor);
	}

	public Donor donorLogin(String email, String password) {
		return repository.findByEmailAndPassword(email,password).orElse(new Donor());
	}

	public List<Donor> getAllDonor(String bloodGroup, String city) {
	
	    if (bloodGroup != null && bloodGroup.trim().isEmpty()) {
	        bloodGroup = null;
	    }
	
	    if (city != null && city.trim().isEmpty()) {
	        city = null;
	    }
	
	    return repository.searchDonors(bloodGroup, city);
	}


	public Donor searchDonor(String email) {
		return repository.findByEmail(email).orElse(new  Donor());
	}

	public Donor searchDonorById(int id) {
		return repository.findById(id).orElse(new Donor());
	}
	
	public void deleteDonor(int id) {
	    repository.deleteById(id);
	}

}
