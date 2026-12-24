package com.example.demo.service;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.Registrations;
public interface Registrations_service {
	public String Registration(Registrations r);
	public String Registrations(List<Registrations> re);
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebyusername(String username);
	public String deletebymobilenumber(Long mobilenumber);
	public Optional<Registrations> Registrationdatabyid(Integer id);
	public Registrations Registrationdatabyemail(String email);
	public Registrations Registrationdatabyusername(String username);
	public Registrations Registrationdatabymobilenumber(Long mobilenumber);
	public List<Registrations>getalldetails();
	
	
}
