package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Registrations;
import com.example.demo.service.Registrations_service;

@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")

public class Registrations_controller {
	final Registrations_service service;

	Registrations_controller(Registrations_service service) {
		this.service = service;
	}
	@PostMapping("/Registration")
	public String Registration(@RequestBody Registrations r) {
		return service.Registration(r);
	}
	@PostMapping("/Registrations")
	public String Registrations(@RequestBody List<Registrations> re) {
		return service.Registrations(re);
	}
	@DeleteMapping("/deleteregister/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deleteregisteremail/{email}")
	public String deletebyemail(@PathVariable String email) {
		return service.deletebyemail(email);
	}
	@DeleteMapping("/deleteregisterusername/{username}")
	public String deletebyusername(@PathVariable String username) {
		return service.deletebyusername(username);
	}
	@DeleteMapping("/deleteregistermobilenumber/{mobilenumber}")
	public String deletebymobilenumber(@PathVariable Long mobilenumber) {
		return service.deletebymobilenumber(mobilenumber);
	}
	@GetMapping("/registerid/{id}")
	public Optional<Registrations> Registrationdatabyid(@PathVariable Integer id){
		return service.Registrationdatabyid(id);
	}
	@GetMapping("/registeremail/{email}")
	public Registrations Registrationdatabyemail(@PathVariable String email) {
		return service.Registrationdatabyemail(email);
	}
	@GetMapping("/registerusername/{username}")
	public Registrations Registrationdatabyusername(@PathVariable String username) {
		return service.Registrationdatabyusername(username);
	}
	@GetMapping("/registermobilenumber/{mobilenumber}")
	public Registrations Registrationdatabymobilenumber(@PathVariable Long mobilenumber) {
		return service.Registrationdatabymobilenumber(mobilenumber);
	}
	@GetMapping("/registrationsdata")
	public List<Registrations>getalldetails() {
		return service.getalldetails();
	}

}
