package com.contactos.service;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.contactos.entity.Contacto;
import com.contactos.enums.ErrorCodeEnum;
import com.contactos.exceptions.ContactosExpection;
import com.contactos.repository.ContactoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ContactoServiceImpl implements ContactoService  {

	private final ContactoRepository contactoRepository;

  
	@Override
	public Contacto agregarContacto(Contacto contacto) {
		if(contactoRepository.existsByNombre(contacto.getNombre())) {
			throw new ContactosExpection(ErrorCodeEnum.VALIDACION_INPUT, "nombre ya existe");
		}
		return contactoRepository.save(contacto);	
	}

	
	@Override
	public Contacto recuperarContactoPorEmail(String email) {
		if(!contactoRepository.existsByEmail(email)) {
			throw new  ContactosExpection (ErrorCodeEnum.CONTACTO_NO_ENCONTRADO, "email no encontrado");
		}
		return contactoRepository.findByEmail(email);
	}

	@Override
	public Contacto recuperarContactoPorId(int idContacto) {
		return contactoRepository.findById(idContacto)
				.orElseThrow(()-> new ContactosExpection (ErrorCodeEnum.CONTACTO_NO_ENCONTRADO, "idcontacto no encontrado"));
	}

	
	@Override
	public Integer eliminarContacto(String email)  {
		
		Integer result= contactoRepository.eliminarPorEmail(email);	
		if(result == 0) {
			throw new  ContactosExpection (ErrorCodeEnum.CONTACTO_NO_ENCONTRADO, "contacto no encontrado");
		}
		return result;
	}

	@Override
	public void eliminarContacto(int idContacto) {
		if (!contactoRepository.existsById(idContacto)) {
	        throw new ContactosExpection(
	        	ErrorCodeEnum.CONTACTO_NO_ENCONTRADO,
	            "IDcontacto no encontrado"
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
			throw new ContactosExpection(ErrorCodeEnum.CONTACTO_NO_ENCONTRADO, "contacto no existe");
		}
		return contactoRepository.save(contacto);	
	}

}
