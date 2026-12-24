package com.example.demo.service.serviceimple;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.Registrations;
import com.example.demo.repository.Registrations_repository;
import com.example.demo.service.Registrations_service;
@Service
public class Registrations_serviceimple implements Registrations_service {
	final Registrations_repository repo;

	Registrations_serviceimple(Registrations_repository repo) {
		this.repo = repo;
	}
	@Override
	public String Registration(com.example.demo.models.Registrations r) {
		repo.save(r);
		return "Successfully Inserted";
	}

	@Override
	public String Registrations(List<com.example.demo.models.Registrations> re) {
		repo.saveAll(re);
		return "Successfully Inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully Deleted:"+email;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully Deleted:"+username;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted:"+mobilenumber;
	}

	@Override
	public Optional<com.example.demo.models.Registrations> Registrationdatabyid(Integer id) {
		
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.Registrations Registrationdatabyemail(String email) {
	
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.Registrations Registrationdatabyusername(String username) {
		
		return repo.findByUsername(username);
	}

	@Override
	public com.example.demo.models.Registrations Registrationdatabymobilenumber(Long mobilenumber) {
		
		return repo.findByMobilenumber(mobilenumber);
	}
	public List<Registrations>getalldetails() {
		return repo.findAll();
	}
}
