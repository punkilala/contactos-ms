package com.contactos.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.contactos.entity.Contacto;
import com.contactos.service.ContactoService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@CrossOrigin(origins = "*") //permitir acceptar peticiones de app javaScript
@RestController
public class ContactoController {
	private final ContactoService contactoService;
	
	@GetMapping(value = "contactos", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Contacto> devolverContactos(){
		return  contactoService.devolverContactos();
		
	}
	
	@GetMapping(value = "contacto/{idContacto}" , consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto getContactoID (@PathVariable("idContacto") int idContacto) {
		return contactoService.recuperarContacto(idContacto);
	}
	
	@GetMapping(value = "contacto/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto getContactoEmail(@PathVariable("email") String email) {
		return contactoService.recuperarContacto(email);
		
	}
	
	@PostMapping(value = "contacto", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto agregarContacto(@RequestBody Contacto contacto) {
		return contactoService.agregarContacto(contacto);
		
	}
	
	@DeleteMapping(value="contacto/eliminarPorId/{idContacto}", produces = MediaType.APPLICATION_JSON_VALUE)
	public HttpStatus eliminarContactoID(@PathVariable("idContacto") int idContacto) {
		contactoService.eliminarContacto(idContacto);
		return HttpStatus.OK;	
	}
	
	@DeleteMapping(value="contacto/eliminarPorEmail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
	public HttpStatus eliminarContactoEmail(@PathVariable("email") String email) {
		contactoService.eliminarContacto(email);
		return HttpStatus.OK;	
	}
	
	@PutMapping(value = "contacto/actualizar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto actualizarContacto(@RequestBody Contacto contacto) {
		return contactoService.actualizarContacto(contacto);
		
	}
	
	
}
