package com.app.hotelsystem.Repository;

import com.app.hotelsystem.Model.Huesped;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HuespedRepository extends JpaRepository<Huesped, Long> {

    Optional<Huesped> findByEmail(String email);

    Optional<Huesped> findByDocumentoIdentidad(String documento);

    Optional<Huesped> findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(String nombre, String apellido);
}
