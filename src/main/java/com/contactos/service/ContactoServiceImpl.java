package com.contactos.service;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.contactos.entity.Contacto;
import com.contactos.repository.ContactoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ContactoServiceImpl implements ContactoService  {

	private final ContactoRepository contactoRepository;

  
	@Override
	public Contacto agregarContacto(Contacto contacto) {
		if(contactoRepository.existsByNombre(contacto.getNombre())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "nombre ya existe");
		}
		return contactoRepository.save(contacto);	
	}

	
	@Override
	public Contacto recuperarContacto(String email) {
		return contactoRepository.findByEmail(email);
	}

	@Override
	public Contacto recuperarContacto(int idContacto) {
		return contactoRepository.findById(idContacto)
				.orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "contacto no encontrado"));
	}

	
	@Override
	public Integer eliminarContacto(String email) {
		
		Integer result= contactoRepository.eliminarPorEmail(email);	
		if(result == 0) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "contacto no encontrado");
		}
		return result;
	}

	@Override
	public void eliminarContacto(int idContacto) {
		if (!contactoRepository.existsById(idContacto)) {
	        throw new ResponseStatusException(
	            HttpStatus.NOT_FOUND,
	            "contacto no encontrado"
	        );
	    }
		contactoRepository.deleteById(idContacto);	
	}

	@Override
	public List<Contacto> devolverContactos() {
		
		return contactoRepository.findAll();
	}

	@Override
	public Contacto actualizarContacto(Contacto contacto) {
		if(!contactoRepository.existsById(contacto.getIdContacto())) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "contacto no existe");
		}
		return contactoRepository.save(contacto);	
	}

}
