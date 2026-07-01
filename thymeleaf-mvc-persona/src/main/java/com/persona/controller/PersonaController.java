package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

import jakarta.validation.Valid;

/*
 * 
 * @GetMapping: DEFINEN RECURSOS HTTP PARA OBTENER INFORMACION
 * 
 * @PostMapping: DEFINE UN RECURSO HTTP PARA ENVIAR INFORMACION
 * 
 * Model: RECUPERA LOS DATOS DE LA VISTA Y EXPONE EN LA VISTA LA INFORMACION
 * 
 * @PathVariable: RECUPERA EL VALOR DE LOS PARAMETROS EN URL
 * 
 */
@Controller
public class PersonaController {

	final IPersonaService service;

	PersonaController(IPersonaService service) {
		this.service = service;
	}
	
	@GetMapping("/listar")
	public String listarAllPersonas(Model model) {
		List<Persona> personas = service.listPersonas();
		model.addAttribute("personas",personas);
		return "index";
	}
	
	@GetMapping("/new")
	public String guardarPersona(Model model) {
		model.addAttribute("persona", new Persona());
		return "form_agregar";
	}
	
	@PostMapping("/save")
	public String savePersona(@Valid @ModelAttribute Persona persona,
			BindingResult result, Model model) {
		if(result.hasErrors()) {
			return "form_agregar";
		}
		service.savePersona(persona);
		return "redirect:/listar";
	}
	
	@GetMapping("/editar/{id}")
	public String editarPersona(@PathVariable int id, Model model) {
		Optional<Persona> persona = service.getPersonaById(id);
		model.addAttribute("persona",persona);
		return "form_editar";
	}
	
	@GetMapping("/eliminar/{id}")
	public String eliminarPersona(@PathVariable int id) {
		service.deletePersona(id);
		return "redirect:/listar";
	}
	
}
