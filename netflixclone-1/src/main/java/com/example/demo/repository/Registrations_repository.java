package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Registrations;

public interface Registrations_repository extends JpaRepository<Registrations, Integer>{

	void deleteByEmail(String email);

	void deleteByUsername(String username);

	void deleteByMobilenumber(Long mobilenumber);

	Registrations findByEmail(String email);

	Registrations findByUsername(String username);

	Registrations findByMobilenumber(Long mobilenumber);

}
