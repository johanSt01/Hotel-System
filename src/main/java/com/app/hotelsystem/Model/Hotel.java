package com.app.hotelsystem.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "hoteles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String ciudad;

    private String direccion;

    @Schema(description = "Numero de estrellas del hotel", example = "1-5")
    private Integer categoria;

    private String telefono;

    @OneToMany(mappedBy = "hotel",  cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Habitacion> habitaciones;
}
