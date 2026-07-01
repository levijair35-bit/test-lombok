package com.persona.dao;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.persona.modelo.Persona;

/*
 * LAS INTERFACES NO SE PROGRAMAN, SOLO SE AÑADEN LOS METODOS QUE SE VAN A IMPLEMENTAR
 * 
 * HIBERNATE		HQL			JPA					Data JPA Spring Boot
 * SAVE, UPDATE,	@Query		persist, merge,		CRUD repository
 * DELETE, GET					remove, get			JPA Repository
 * 													Mongo Repository
 */			
public interface IPersonaDao extends JpaRepository<Persona, Serializable>{

}
