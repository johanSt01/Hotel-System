package com.app.hotelsystem.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perfiles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PerfilContacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String telefono;

    private String telefonoEmergencia;

    private String direccion;

    private String pais;

    private String nacionalidad;

    @OneToOne(mappedBy = "perfilContacto", fetch = FetchType.LAZY)
    private Huesped huesped;
}
