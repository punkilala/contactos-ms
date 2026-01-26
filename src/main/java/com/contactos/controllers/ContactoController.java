package com.contactos.controllers;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.contactos.entity.Contacto;
import com.contactos.service.ContactoService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@CrossOrigin(origins = "*") //permitir acceptar peticiones de app javaScript
@RestController
public class ContactoController {
	private final ContactoService contactoService;
	
	@GetMapping(value = "/contactos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Contacto>> devolverContactos(){
		List<Contacto> contactos = contactoService.devolverContactos();
		HttpHeaders headers = new HttpHeaders();
		headers.add("totalContactos", String.valueOf(contactos.size()));
		return new ResponseEntity<List<Contacto>>(
				contactos, headers, HttpStatus.OK);
	}
	
	@GetMapping(value = "/contactoPorId/{idContacto}" ,  produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto getContactoID (@PathVariable("idContacto") int idContacto) {
	    return contactoService.recuperarContactoPorId(idContacto);
	}
	
	@GetMapping(value = "/contactoPorEmail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto getContactoEmail(@PathVariable("email") String email) {
		    return contactoService.recuperarContactoPorEmail(email);
	}
	
	@ResponseStatus(code = HttpStatus.CREATED) //para cuando la respuesta siempre es fija, si hay error ya devuelve ResponseEntity GlogalExceptionHandler
	@PostMapping(value = "/contacto", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto agregarContacto(@RequestBody Contacto contacto) {
		return contactoService.agregarContacto(contacto);
		
	}
	
	@DeleteMapping(value="/contacto/eliminarPorId/{idContacto}", produces = MediaType.APPLICATION_JSON_VALUE)
	public HttpStatus eliminarContactoID(@PathVariable("idContacto") int idContacto) {
		contactoService.eliminarContacto(idContacto);
		return HttpStatus.OK;	
	}
	
	@DeleteMapping(value="/contacto/eliminarPorEmail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
	public HttpStatus eliminarContactoEmail(@PathVariable("email") String email) {
		contactoService.eliminarContacto(email);
		return HttpStatus.OK;	
	}
	
	@PutMapping(value = "contacto/actualizar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public Contacto actualizarContacto(@RequestBody Contacto contacto) {
		return contactoService.actualizarContacto(contacto);
		
	}
	
	
}
