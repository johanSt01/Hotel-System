package com.app.hotelsystem.Model;

import com.app.hotelsystem.Model.Enum.TipoHabitacion;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "habitaciones")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numeroHabitacion;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoHabitacion tipo;

    @Column(nullable = false)
    private Double precioNoche;

    private boolean disponible;

    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;
}
