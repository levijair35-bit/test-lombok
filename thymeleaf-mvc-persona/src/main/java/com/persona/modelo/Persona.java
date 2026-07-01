package com.persona.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="PERSONA")
public class Persona {
		
	/*															RECUPERA
	 * FORMULARIO ----> CAJA DE TEXTO ENVIA EL DATO AL MODELO - SERIAIZABLE
	 * 
	 * INTEGER: ES UN OBJETO
	 * INT: TIPO DE DATO PRIMITIVO
	 */
	
	@Id
	@Column(name = "ID", nullable = false)
	@GeneratedValue (strategy = GenerationType.AUTO)
		private Integer id;
	
	@NotBlank(message = "El nombre es obligatorio")
	@Column(name = "NOMBRE", nullable = false)
		private String nombre;
	
	@NotBlank(message = "Debe tener un telefono")
	@Column(name = "TELEFONO", nullable = false)
		private String telefono;
		
		//CONSTRUCTORS METHODS
		public Persona() {
			super();
			// TODO Auto-generated constructor stub
		}

		
		public Persona(Integer id, String nombre, String telefono) {
			super();
			this.id = id;
			this.nombre = nombre;
			this.telefono = telefono;
		}

		//GETTERS AND SETTERS
		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getTelefono() {
			return telefono;
		}

		public void setTelefono(String telefono) {
			this.telefono = telefono;
		}
		
		
	}
	
