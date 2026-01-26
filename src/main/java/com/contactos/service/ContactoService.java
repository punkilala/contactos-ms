package com.contactos.service;

import java.util.List;

import com.contactos.entity.Contacto;
import com.contactos.exceptions.ContactosExpection;

public interface ContactoService {
	
	List<Contacto> devolverContactos();
	Contacto recuperarContactoPorId (int idContacto);
	Contacto recuperarContactoPorEmail (String email);
	Contacto agregarContacto (Contacto contacto);
	void eliminarContacto (int idContacto);
	Integer eliminarContacto (String email);
	Contacto actualizarContacto (Contacto contacto);

}