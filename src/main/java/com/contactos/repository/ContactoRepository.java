package com.contactos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.contactos.entity.Contacto;
import jakarta.transaction.Transactional;



public interface ContactoRepository extends JpaRepository<Contacto, Integer> {
	Contacto findByEmail(String email);
	
	@Transactional
	@Modifying
	@Query("DELETE FROM Contacto c WHERE c.email = :email")
	int eliminarPorEmail(@Param("email") String email);
	
	boolean existsByEmail (String email);
	boolean existsByNombre(String  nombre);

}
