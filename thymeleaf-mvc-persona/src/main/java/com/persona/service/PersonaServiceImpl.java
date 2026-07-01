package com.persona.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.persona.dao.IPersonaDao;
import com.persona.modelo.Persona;

@Service
public class PersonaServiceImpl implements IPersonaService{

	private final IPersonaDao iPersonaDao;

	PersonaServiceImpl(IPersonaDao iPersonaDao) {
		this.iPersonaDao = iPersonaDao;
	}
	
	@Override
	public List<Persona> listPersonas() {
		return (List<Persona>) iPersonaDao.findAll();
	}

	@Override
	public Optional<Persona> getPersonaById(int id) {
		return iPersonaDao.findById(id);
	}

	@Override
	public int savePersona(Persona persona) {
		int result = 0;
		Persona p = iPersonaDao.save(persona);
		if(!p.equals(null)) {
			result = 1;
		}
		return result;
	}

	@Override
	public void deletePersona(int id) {
		iPersonaDao.deleteById(id);
		
	}

	
	
}
